
package br.edu.soa.restaurante.soap;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de Pedido complex type.</p>
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.</p>
 * 
 * <pre>{@code
 * <complexType name="Pedido">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="mesaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="dataHora" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="situacao" type="{http://restaurante.soa.edu.br/v2}SituacaoPedido"/>
 *         <element name="itens" type="{http://restaurante.soa.edu.br/v2}ItemPedido" maxOccurs="unbounded" minOccurs="0"/>
 *         <element name="total" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Pedido", propOrder = {
    "id",
    "mesaId",
    "dataHora",
    "situacao",
    "itens",
    "total"
})
public class Pedido {

    protected long id;
    protected long mesaId;
    @XmlElement(required = true)
    protected String dataHora;
    @XmlElement(required = true)
    @XmlSchemaType(name = "string")
    protected SituacaoPedido situacao;
    protected List<ItemPedido> itens;
    @XmlElement(required = true)
    protected BigDecimal total;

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
     * Obtém o valor da propriedade mesaId.
     * 
     */
    public long getMesaId() {
        return mesaId;
    }

    /**
     * Define o valor da propriedade mesaId.
     * 
     */
    public void setMesaId(long value) {
        this.mesaId = value;
    }

    /**
     * Obtém o valor da propriedade dataHora.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataHora() {
        return dataHora;
    }

    /**
     * Define o valor da propriedade dataHora.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataHora(String value) {
        this.dataHora = value;
    }

    /**
     * Obtém o valor da propriedade situacao.
     * 
     * @return
     *     possible object is
     *     {@link SituacaoPedido }
     *     
     */
    public SituacaoPedido getSituacao() {
        return situacao;
    }

    /**
     * Define o valor da propriedade situacao.
     * 
     * @param value
     *     allowed object is
     *     {@link SituacaoPedido }
     *     
     */
    public void setSituacao(SituacaoPedido value) {
        this.situacao = value;
    }

    /**
     * Gets the value of the itens property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the itens property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getItens().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ItemPedido }
     * </p>
     * 
     * 
     * @return
     *     The value of the itens property.
     */
    public List<ItemPedido> getItens() {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        return this.itens;
    }

    /**
     * Obtém o valor da propriedade total.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Define o valor da propriedade total.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotal(BigDecimal value) {
        this.total = value;
    }

}
