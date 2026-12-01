
package br.edu.soa.restaurante.soap;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de Produto complex type.</p>
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.</p>
 * 
 * <pre>{@code
 * <complexType name="Produto">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="categoriaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="nome" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="descricao" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="imagem" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="preco" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="porcao" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="disponivel" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Produto", propOrder = {
    "id",
    "categoriaId",
    "nome",
    "descricao",
    "imagem",
    "preco",
    "porcao",
    "disponivel"
})
public class Produto {

    protected long id;
    protected long categoriaId;
    @XmlElement(required = true)
    protected String nome;
    @XmlElement(required = true)
    protected String descricao;
    @XmlElement(required = true)
    protected String imagem;
    @XmlElement(required = true)
    protected BigDecimal preco;
    @XmlElement(required = true)
    protected String porcao;
    protected boolean disponivel;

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

    /**
     * Obtém o valor da propriedade nome.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o valor da propriedade nome.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNome(String value) {
        this.nome = value;
    }

    /**
     * Obtém o valor da propriedade descricao.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Define o valor da propriedade descricao.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescricao(String value) {
        this.descricao = value;
    }

    /**
     * Obtém o valor da propriedade imagem.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImagem() {
        return imagem;
    }

    /**
     * Define o valor da propriedade imagem.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImagem(String value) {
        this.imagem = value;
    }

    /**
     * Obtém o valor da propriedade preco.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPreco() {
        return preco;
    }

    /**
     * Define o valor da propriedade preco.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPreco(BigDecimal value) {
        this.preco = value;
    }

    /**
     * Obtém o valor da propriedade porcao.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPorcao() {
        return porcao;
    }

    /**
     * Define o valor da propriedade porcao.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPorcao(String value) {
        this.porcao = value;
    }

    /**
     * Obtém o valor da propriedade disponivel.
     * 
     */
    public boolean isDisponivel() {
        return disponivel;
    }

    /**
     * Define o valor da propriedade disponivel.
     * 
     */
    public void setDisponivel(boolean value) {
        this.disponivel = value;
    }

}
