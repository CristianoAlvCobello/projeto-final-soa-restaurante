
package br.edu.soa.restaurante.soap;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Classe Java de SituacaoPedido.</p>
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.</p>
 * <pre>{@code
 * <simpleType name="SituacaoPedido">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="ABERTO"/>
 *     <enumeration value="FECHADO"/>
 *     <enumeration value="CANCELADO"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "SituacaoPedido")
@XmlEnum
public enum SituacaoPedido {

    ABERTO,
    FECHADO,
    CANCELADO;

    public String value() {
        return name();
    }

    public static SituacaoPedido fromValue(String v) {
        return valueOf(v);
    }

}
