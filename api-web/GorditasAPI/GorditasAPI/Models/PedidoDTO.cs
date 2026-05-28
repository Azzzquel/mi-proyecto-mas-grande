namespace GorditasAPI.Models
{
    public class PedidoDTO
    {
        public string nombre_alumno { get; set; } = null!;
        public string telefono_alumno { get; set; } = null!;
        public List<DetalleDTO> productos { get; set; } = new();
    }

    public class DetalleDTO
    {
        public int id_producto { get; set; }
        public int cantidad { get; set; }
    }
}
