
package br.edu.soa.restaurante.soap;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Classe Java de SituacaoMesa.</p>
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.</p>
 * <pre>{@code
 * <simpleType name="SituacaoMesa">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="LIVRE"/>
 *     <enumeration value="OCUPADA"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "SituacaoMesa")
@XmlEnum
public enum SituacaoMesa {

    LIVRE,
    OCUPADA;

    public String value() {
        return name();
    }

    public static SituacaoMesa fromValue(String v) {
        return valueOf(v);
    }

}
