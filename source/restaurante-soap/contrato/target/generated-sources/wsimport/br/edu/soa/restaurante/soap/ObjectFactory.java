
package br.edu.soa.restaurante.soap;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the br.edu.soa.restaurante.soap package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ErroNegocio_QNAME = new QName("http://restaurante.soa.edu.br/v2", "ErroNegocio");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: br.edu.soa.restaurante.soap
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ErroNegocio }
     * 
     * @return
     *     the new instance of {@link ErroNegocio }
     */
    public ErroNegocio createErroNegocio() {
        return new ErroNegocio();
    }

    /**
     * Create an instance of {@link CriarMesa }
     * 
     * @return
     *     the new instance of {@link CriarMesa }
     */
    public CriarMesa createCriarMesa() {
        return new CriarMesa();
    }

    /**
     * Create an instance of {@link MesaEntrada }
     * 
     * @return
     *     the new instance of {@link MesaEntrada }
     */
    public MesaEntrada createMesaEntrada() {
        return new MesaEntrada();
    }

    /**
     * Create an instance of {@link CriarMesaResponse }
     * 
     * @return
     *     the new instance of {@link CriarMesaResponse }
     */
    public CriarMesaResponse createCriarMesaResponse() {
        return new CriarMesaResponse();
    }

    /**
     * Create an instance of {@link Mesa }
     * 
     * @return
     *     the new instance of {@link Mesa }
     */
    public Mesa createMesa() {
        return new Mesa();
    }

    /**
     * Create an instance of {@link ConsultarMesa }
     * 
     * @return
     *     the new instance of {@link ConsultarMesa }
     */
    public ConsultarMesa createConsultarMesa() {
        return new ConsultarMesa();
    }

    /**
     * Create an instance of {@link ConsultarMesaResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarMesaResponse }
     */
    public ConsultarMesaResponse createConsultarMesaResponse() {
        return new ConsultarMesaResponse();
    }

    /**
     * Create an instance of {@link ListarMesas }
     * 
     * @return
     *     the new instance of {@link ListarMesas }
     */
    public ListarMesas createListarMesas() {
        return new ListarMesas();
    }

    /**
     * Create an instance of {@link ListarMesasResponse }
     * 
     * @return
     *     the new instance of {@link ListarMesasResponse }
     */
    public ListarMesasResponse createListarMesasResponse() {
        return new ListarMesasResponse();
    }

    /**
     * Create an instance of {@link AtualizarMesa }
     * 
     * @return
     *     the new instance of {@link AtualizarMesa }
     */
    public AtualizarMesa createAtualizarMesa() {
        return new AtualizarMesa();
    }

    /**
     * Create an instance of {@link AtualizarMesaResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarMesaResponse }
     */
    public AtualizarMesaResponse createAtualizarMesaResponse() {
        return new AtualizarMesaResponse();
    }

    /**
     * Create an instance of {@link ExcluirMesa }
     * 
     * @return
     *     the new instance of {@link ExcluirMesa }
     */
    public ExcluirMesa createExcluirMesa() {
        return new ExcluirMesa();
    }

    /**
     * Create an instance of {@link ExcluirMesaResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirMesaResponse }
     */
    public ExcluirMesaResponse createExcluirMesaResponse() {
        return new ExcluirMesaResponse();
    }

    /**
     * Create an instance of {@link CriarCategoria }
     * 
     * @return
     *     the new instance of {@link CriarCategoria }
     */
    public CriarCategoria createCriarCategoria() {
        return new CriarCategoria();
    }

    /**
     * Create an instance of {@link CategoriaEntrada }
     * 
     * @return
     *     the new instance of {@link CategoriaEntrada }
     */
    public CategoriaEntrada createCategoriaEntrada() {
        return new CategoriaEntrada();
    }

    /**
     * Create an instance of {@link CriarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link CriarCategoriaResponse }
     */
    public CriarCategoriaResponse createCriarCategoriaResponse() {
        return new CriarCategoriaResponse();
    }

    /**
     * Create an instance of {@link Categoria }
     * 
     * @return
     *     the new instance of {@link Categoria }
     */
    public Categoria createCategoria() {
        return new Categoria();
    }

    /**
     * Create an instance of {@link ConsultarCategoria }
     * 
     * @return
     *     the new instance of {@link ConsultarCategoria }
     */
    public ConsultarCategoria createConsultarCategoria() {
        return new ConsultarCategoria();
    }

    /**
     * Create an instance of {@link ConsultarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarCategoriaResponse }
     */
    public ConsultarCategoriaResponse createConsultarCategoriaResponse() {
        return new ConsultarCategoriaResponse();
    }

    /**
     * Create an instance of {@link ListarCategorias }
     * 
     * @return
     *     the new instance of {@link ListarCategorias }
     */
    public ListarCategorias createListarCategorias() {
        return new ListarCategorias();
    }

    /**
     * Create an instance of {@link ListarCategoriasResponse }
     * 
     * @return
     *     the new instance of {@link ListarCategoriasResponse }
     */
    public ListarCategoriasResponse createListarCategoriasResponse() {
        return new ListarCategoriasResponse();
    }

    /**
     * Create an instance of {@link AtualizarCategoria }
     * 
     * @return
     *     the new instance of {@link AtualizarCategoria }
     */
    public AtualizarCategoria createAtualizarCategoria() {
        return new AtualizarCategoria();
    }

    /**
     * Create an instance of {@link AtualizarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarCategoriaResponse }
     */
    public AtualizarCategoriaResponse createAtualizarCategoriaResponse() {
        return new AtualizarCategoriaResponse();
    }

    /**
     * Create an instance of {@link ExcluirCategoria }
     * 
     * @return
     *     the new instance of {@link ExcluirCategoria }
     */
    public ExcluirCategoria createExcluirCategoria() {
        return new ExcluirCategoria();
    }

    /**
     * Create an instance of {@link ExcluirCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirCategoriaResponse }
     */
    public ExcluirCategoriaResponse createExcluirCategoriaResponse() {
        return new ExcluirCategoriaResponse();
    }

    /**
     * Create an instance of {@link CriarProduto }
     * 
     * @return
     *     the new instance of {@link CriarProduto }
     */
    public CriarProduto createCriarProduto() {
        return new CriarProduto();
    }

    /**
     * Create an instance of {@link ProdutoEntrada }
     * 
     * @return
     *     the new instance of {@link ProdutoEntrada }
     */
    public ProdutoEntrada createProdutoEntrada() {
        return new ProdutoEntrada();
    }

    /**
     * Create an instance of {@link CriarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link CriarProdutoResponse }
     */
    public CriarProdutoResponse createCriarProdutoResponse() {
        return new CriarProdutoResponse();
    }

    /**
     * Create an instance of {@link Produto }
     * 
     * @return
     *     the new instance of {@link Produto }
     */
    public Produto createProduto() {
        return new Produto();
    }

    /**
     * Create an instance of {@link ConsultarProduto }
     * 
     * @return
     *     the new instance of {@link ConsultarProduto }
     */
    public ConsultarProduto createConsultarProduto() {
        return new ConsultarProduto();
    }

    /**
     * Create an instance of {@link ConsultarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarProdutoResponse }
     */
    public ConsultarProdutoResponse createConsultarProdutoResponse() {
        return new ConsultarProdutoResponse();
    }

    /**
     * Create an instance of {@link ListarProdutos }
     * 
     * @return
     *     the new instance of {@link ListarProdutos }
     */
    public ListarProdutos createListarProdutos() {
        return new ListarProdutos();
    }

    /**
     * Create an instance of {@link ListarProdutosResponse }
     * 
     * @return
     *     the new instance of {@link ListarProdutosResponse }
     */
    public ListarProdutosResponse createListarProdutosResponse() {
        return new ListarProdutosResponse();
    }

    /**
     * Create an instance of {@link AtualizarProduto }
     * 
     * @return
     *     the new instance of {@link AtualizarProduto }
     */
    public AtualizarProduto createAtualizarProduto() {
        return new AtualizarProduto();
    }

    /**
     * Create an instance of {@link AtualizarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarProdutoResponse }
     */
    public AtualizarProdutoResponse createAtualizarProdutoResponse() {
        return new AtualizarProdutoResponse();
    }

    /**
     * Create an instance of {@link ExcluirProduto }
     * 
     * @return
     *     the new instance of {@link ExcluirProduto }
     */
    public ExcluirProduto createExcluirProduto() {
        return new ExcluirProduto();
    }

    /**
     * Create an instance of {@link ExcluirProdutoResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirProdutoResponse }
     */
    public ExcluirProdutoResponse createExcluirProdutoResponse() {
        return new ExcluirProdutoResponse();
    }

    /**
     * Create an instance of {@link ListarProdutosPorCategoria }
     * 
     * @return
     *     the new instance of {@link ListarProdutosPorCategoria }
     */
    public ListarProdutosPorCategoria createListarProdutosPorCategoria() {
        return new ListarProdutosPorCategoria();
    }

    /**
     * Create an instance of {@link ListarProdutosPorCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link ListarProdutosPorCategoriaResponse }
     */
    public ListarProdutosPorCategoriaResponse createListarProdutosPorCategoriaResponse() {
        return new ListarProdutosPorCategoriaResponse();
    }

    /**
     * Create an instance of {@link AbrirPedido }
     * 
     * @return
     *     the new instance of {@link AbrirPedido }
     */
    public AbrirPedido createAbrirPedido() {
        return new AbrirPedido();
    }

    /**
     * Create an instance of {@link AbrirPedidoResponse }
     * 
     * @return
     *     the new instance of {@link AbrirPedidoResponse }
     */
    public AbrirPedidoResponse createAbrirPedidoResponse() {
        return new AbrirPedidoResponse();
    }

    /**
     * Create an instance of {@link Pedido }
     * 
     * @return
     *     the new instance of {@link Pedido }
     */
    public Pedido createPedido() {
        return new Pedido();
    }

    /**
     * Create an instance of {@link ConsultarPedido }
     * 
     * @return
     *     the new instance of {@link ConsultarPedido }
     */
    public ConsultarPedido createConsultarPedido() {
        return new ConsultarPedido();
    }

    /**
     * Create an instance of {@link ConsultarPedidoResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarPedidoResponse }
     */
    public ConsultarPedidoResponse createConsultarPedidoResponse() {
        return new ConsultarPedidoResponse();
    }

    /**
     * Create an instance of {@link ListarPedidos }
     * 
     * @return
     *     the new instance of {@link ListarPedidos }
     */
    public ListarPedidos createListarPedidos() {
        return new ListarPedidos();
    }

    /**
     * Create an instance of {@link ListarPedidosResponse }
     * 
     * @return
     *     the new instance of {@link ListarPedidosResponse }
     */
    public ListarPedidosResponse createListarPedidosResponse() {
        return new ListarPedidosResponse();
    }

    /**
     * Create an instance of {@link ListarPedidosPorMesa }
     * 
     * @return
     *     the new instance of {@link ListarPedidosPorMesa }
     */
    public ListarPedidosPorMesa createListarPedidosPorMesa() {
        return new ListarPedidosPorMesa();
    }

    /**
     * Create an instance of {@link ListarPedidosPorMesaResponse }
     * 
     * @return
     *     the new instance of {@link ListarPedidosPorMesaResponse }
     */
    public ListarPedidosPorMesaResponse createListarPedidosPorMesaResponse() {
        return new ListarPedidosPorMesaResponse();
    }

    /**
     * Create an instance of {@link AdicionarItem }
     * 
     * @return
     *     the new instance of {@link AdicionarItem }
     */
    public AdicionarItem createAdicionarItem() {
        return new AdicionarItem();
    }

    /**
     * Create an instance of {@link AdicionarItemResponse }
     * 
     * @return
     *     the new instance of {@link AdicionarItemResponse }
     */
    public AdicionarItemResponse createAdicionarItemResponse() {
        return new AdicionarItemResponse();
    }

    /**
     * Create an instance of {@link AtualizarQuantidadeItem }
     * 
     * @return
     *     the new instance of {@link AtualizarQuantidadeItem }
     */
    public AtualizarQuantidadeItem createAtualizarQuantidadeItem() {
        return new AtualizarQuantidadeItem();
    }

    /**
     * Create an instance of {@link AtualizarQuantidadeItemResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarQuantidadeItemResponse }
     */
    public AtualizarQuantidadeItemResponse createAtualizarQuantidadeItemResponse() {
        return new AtualizarQuantidadeItemResponse();
    }

    /**
     * Create an instance of {@link RemoverItem }
     * 
     * @return
     *     the new instance of {@link RemoverItem }
     */
    public RemoverItem createRemoverItem() {
        return new RemoverItem();
    }

    /**
     * Create an instance of {@link RemoverItemResponse }
     * 
     * @return
     *     the new instance of {@link RemoverItemResponse }
     */
    public RemoverItemResponse createRemoverItemResponse() {
        return new RemoverItemResponse();
    }

    /**
     * Create an instance of {@link FecharPedido }
     * 
     * @return
     *     the new instance of {@link FecharPedido }
     */
    public FecharPedido createFecharPedido() {
        return new FecharPedido();
    }

    /**
     * Create an instance of {@link FecharPedidoResponse }
     * 
     * @return
     *     the new instance of {@link FecharPedidoResponse }
     */
    public FecharPedidoResponse createFecharPedidoResponse() {
        return new FecharPedidoResponse();
    }

    /**
     * Create an instance of {@link CancelarPedido }
     * 
     * @return
     *     the new instance of {@link CancelarPedido }
     */
    public CancelarPedido createCancelarPedido() {
        return new CancelarPedido();
    }

    /**
     * Create an instance of {@link CancelarPedidoResponse }
     * 
     * @return
     *     the new instance of {@link CancelarPedidoResponse }
     */
    public CancelarPedidoResponse createCancelarPedidoResponse() {
        return new CancelarPedidoResponse();
    }

    /**
     * Create an instance of {@link ItemPedido }
     * 
     * @return
     *     the new instance of {@link ItemPedido }
     */
    public ItemPedido createItemPedido() {
        return new ItemPedido();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ErroNegocio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ErroNegocio }{@code >}
     */
    @XmlElementDecl(namespace = "http://restaurante.soa.edu.br/v2", name = "ErroNegocio")
    public JAXBElement<ErroNegocio> createErroNegocio(ErroNegocio value) {
        return new JAXBElement<>(_ErroNegocio_QNAME, ErroNegocio.class, null, value);
    }

}
