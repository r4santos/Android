import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "veiculos")
class VeiculoModel {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    @ColumnInfo(name = "marca")
    var marca: String = ""

    @ColumnInfo(name = "modelo")
    var modelo: String = ""

    @ColumnInfo(name = "ano")
    var ano: String = ""

    @ColumnInfo(name = "placa")
    var placa: String = ""

    @ColumnInfo(name = "cor")
    var cor: String = ""

    @ColumnInfo(name = "tipo")
    var tipo: String = ""

    @ColumnInfo(name = "kilometros")
    var kilometros: String = ""

    @ColumnInfo(name = "combustivel")
    var combustivel: String = ""

    @ColumnInfo(name = "disponivel")
    var disponivel: String = ""

    @ColumnInfo(name = "proprietário")
    var proprietario: String = "Rafael Lima Santos Pereira"
}