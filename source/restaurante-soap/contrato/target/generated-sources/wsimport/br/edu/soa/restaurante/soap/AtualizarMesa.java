
package br.edu.soa.restaurante.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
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
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="mesa" type="{http://restaurante.soa.edu.br/v2}MesaEntrada"/>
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
    "id",
    "mesa"
})
@XmlRootElement(name = "atualizarMesa")
public class AtualizarMesa {

    protected long id;
    @XmlElement(required = true)
    protected MesaEntrada mesa;

    /**
     * Obtém o valor da propriedade id.
     * 
     */
    public long getId() {
        return id;
    }

    /**
     * Define o valor da propriedade id.
     * 
     */
    public void setId(long value) {
        this.id = value;
    }

    /**
     * Obtém o valor da propriedade mesa.
     * 
     * @return
     *     possible object is
     *     {@link MesaEntrada }
     *     
     */
    public MesaEntrada getMesa() {
        return mesa;
    }

    /**
     * Define o valor da propriedade mesa.
     * 
     * @param value
     *     allowed object is
     *     {@link MesaEntrada }
     *     
     */
    public void setMesa(MesaEntrada value) {
        this.mesa = value;
    }

}
