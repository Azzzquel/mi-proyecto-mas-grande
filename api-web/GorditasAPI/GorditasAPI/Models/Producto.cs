using System.ComponentModel.DataAnnotations;

namespace GorditasAPI.Models
{
    public class Producto
    {
        [Key]
        public int id_producto { get; set; }
        public string nombre { get; set; } = null!;
        public decimal precio { get; set; }
        public bool disponible { get; set; }
    }
}
