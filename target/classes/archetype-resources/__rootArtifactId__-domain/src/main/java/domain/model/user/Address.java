#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package}.domain.model.user;

import lombok.Data;

@Data
public class Address {
    private String city;
    private String street;
}