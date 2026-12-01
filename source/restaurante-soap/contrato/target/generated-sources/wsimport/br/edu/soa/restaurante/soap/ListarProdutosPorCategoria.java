
package br.edu.soa.restaurante.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de anonymous complex type.</p>
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="categoriaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "categoriaId"
})
@XmlRootElement(name = "listarProdutosPorCategoria")
public class ListarProdutosPorCategoria {

    protected long categoriaId;

    /**
     * Obtém o valor da propriedade categoriaId.
     * 
     */
    public long getCategoriaId() {
        return categoriaId;
    }

    /**
     * Define o valor da propriedade categoriaId.
     * 
     */
    public void setCategoriaId(long value) {
        this.categoriaId = value;
    }

}
