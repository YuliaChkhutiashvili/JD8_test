@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    ShopRepository shopRepo;
    @Mock
    ProductRepository productRepo;
    @Mock
    UserRepository userRepo;
    @InjectMocks
    OrderServiceImpl orderService;

    @Test
    void whenBuy_thenOrderCreated_andQuantitiesReduced() {
        // подготовка
        Shop shop = new Shop();
        // ... заполнить shop с ShopProduct (productId "p1", quantity 10, price 100)
        when(shopRepo.findById(shop.getId())).thenReturn(Optional.of(shop));
        User user = new User(); user.setUsername("user1");
        when(userRepo.findByUsername("user1")).thenReturn(Optional.of(user));

        PurchaseRequest req = new PurchaseRequest();
        req.addItem("p1", 2);

        // вызов
        Order order = orderService.buy("user1", shop.getId(), req);

        // проверки
        assertEquals(1, order.getItems().size());
        assertEquals(200.0, order.getTotal());

        ArgumentCaptor<Shop> captor = ArgumentCaptor.forClass(Shop.class);
        verify(shopRepo, times(1)).save(captor.capture());
        Shop saved = captor.getValue();
        assertEquals(8, saved.getProducts().get("p1").getQuantity());
    }
}
