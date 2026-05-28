using System.ComponentModel.DataAnnotations;

namespace GorditasAPI.Models
{
    public class Pedido
    {
        [Key]
        public int id_pedido { get; set; }
        public string nombre_alumno { get; set; } = null!;
        public string telefono_alumno { get; set; } = null!;
        public DateTime fecha_hora { get; set; } = DateTime.Now;
        public string estatus { get; set; } = "Pendiente";
        public decimal total { get; set; }
    }
}
