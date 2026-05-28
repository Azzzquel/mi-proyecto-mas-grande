using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace GorditasAPI.Models
{
    [Table("Detalle_Pedidos")] // Mapea exacto al nombre con guion bajo en SQL
    public class DetallePedido
    {
        [Key]
        public int id_detalle { get; set; }
        public int id_pedido { get; set; }
        public int id_producto { get; set; }
        public int cantidad { get; set; }
        public decimal subtotal { get; set; }
    }
}