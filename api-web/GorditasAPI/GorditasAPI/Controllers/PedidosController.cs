using GorditasAPI.Data;
using GorditasAPI.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;

namespace GorditasAPI.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class PedidosController : ControllerBase
    {
        private readonly AppDbContext _context;

        public PedidosController(AppDbContext context)
        {
            _context = context;
        }

        // 1. POST: api/Pedidos (Para que la app del Alumno mande su orden)
        [HttpPost]
        public async Task<IActionResult> CrearPedido([FromBody] PedidoDTO dto)
        {
            if (dto == null || !dto.productos.Any()) return BadRequest("El pedido está vacío.");

            decimal totalPedido = 0;
            var detallesAInsertar = new List<DetallePedido>();

            // Creamos la cabecera del pedido primero
            var nuevoPedido = new Pedido
            {
                nombre_alumno = dto.nombre_alumno,
                telefono_alumno = dto.telefono_alumno,
                fecha_hora = DateTime.Now,
                estatus = "Pendiente",
                total = 0 // Lo calcularemos en el ciclo de abajo
            };

            _context.Pedidos.Add(nuevoPedido);
            await _context.SaveChangesAsync(); // Guarda para generar el id_pedido

            // Procesamos cada gordita/bebida del carrito
            foreach (var item in dto.productos)
            {
                var producto = await _context.Productos.FindAsync(item.id_producto);
                if (producto == null) return NotFound($"El producto con ID {item.id_producto} no existe.");

                decimal subtotal = producto.precio * item.cantidad;
                totalPedido += subtotal;

                detallesAInsertar.Add(new DetallePedido
                {
                    id_pedido = nuevoPedido.id_pedido,
                    id_producto = item.id_producto,
                    cantidad = item.cantidad,
                    subtotal = subtotal
                });
            }

            // Actualizamos el total real del pedido
            nuevoPedido.total = totalPedido;
            _context.DetallePedidos.AddRange(detallesAInsertar);
            await _context.SaveChangesAsync();

            return Ok(new { mensaje = "¡Pedido registrado con éxito!", id_pedido = nuevoPedido.id_pedido, total = totalPedido });
        }

        // 2. GET: api/Pedidos/Activos (Para la app del puesto: ver pedidos que no se han entregado)
        [HttpGet("Activos")]
        public async Task<IActionResult> GetPedidosActivos()
        {
            var pedidos = await _context.Pedidos
                .Where(p => p.estatus != "Entregado")
                .OrderBy(p => p.fecha_hora)
                .ToListAsync();

            return Ok(pedidos);
        }

        // 3. PUT: api/Pedidos/CambiarEstatus/5 (Para la app del puesto: avanzar de Pendiente -> En Preparación -> Listo -> Entregado)
        [HttpPut("CambiarEstatus/{id}")]
        public async Task<IActionResult> CambiarEstatus(int id, [FromBody] string nuevoEstatus)
        {
            var pedido = await _context.Pedidos.FindAsync(id);
            if (pedido == null) return NotFound("Pedido no encontrado.");

            pedido.estatus = nuevoEstatus;
            await _context.SaveChangesAsync();

            return Ok(new { mensaje = $"Estatus actualizado a {nuevoEstatus}" });
        }
    }
}
