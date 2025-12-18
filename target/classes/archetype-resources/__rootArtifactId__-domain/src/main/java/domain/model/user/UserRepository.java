#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package}.domain.model.user;

// 这是个接口！不要依赖 MyBatis！
public interface UserRepository {
    User save(User user);
}