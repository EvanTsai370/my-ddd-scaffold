#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package}.common.exception;

public interface IErrorCode {
    String getCode();
    String getMsgKey();
}