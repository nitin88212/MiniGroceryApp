package com.example.minigroceryapp.ui

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete

import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.minigroceryapp.R
import com.example.minigroceryapp.data.local.CartItem
import com.example.minigroceryapp.model.Product
import com.example.minigroceryapp.ui.cart.CartViewModel
import com.example.minigroceryapp.ui.home.HomeViewModel
import com.example.minigroceryapp.ui.theme.AppBlack
import com.example.minigroceryapp.ui.theme.GrayDark
import com.example.minigroceryapp.ui.theme.GrayLight
import com.example.minigroceryapp.ui.theme.IceBlue
import com.example.minigroceryapp.ui.theme.MiniGroceryAppTheme
import com.example.minigroceryapp.ui.theme.MistBlue
import com.example.minigroceryapp.ui.theme.OceanBlue
import com.example.minigroceryapp.ui.theme.OfferBlue
import com.example.minigroceryapp.ui.theme.SkyBlue
import com.example.minigroceryapp.ui.theme.SuccessTeal
import com.example.minigroceryapp.util.CurrencyFormatter
import kotlin.random.Random

@Composable
fun GroceryApp(
    homeViewModel: HomeViewModel,
    cartViewModel: CartViewModel
) {
    var destination by rememberSaveable { mutableStateOf(AppScreen.Login.name) }
    var orderDetails by rememberSaveable(stateSaver = OrderDetailsSaver) {
        mutableStateOf<OrderDetails?>(null)
    }
    val screen = AppScreen.valueOf(destination)

    Scaffold(
        bottomBar = {
            if (screen != AppScreen.Login && screen != AppScreen.OrderSuccess) {
                BottomNavBar(
                    currentScreen = screen,
                    cartCount = cartViewModel.allCartItems.observeAsState(emptyList()).value.sumOf { it.quantity },
                    onNavigate = { destination = it.name }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (screen) {
                AppScreen.Login -> LoginScreen(
                    onLoggedIn = { destination = AppScreen.Home.name }
                )
                AppScreen.Home -> HomeScreen(
                    homeViewModel = homeViewModel,
                    cartViewModel = cartViewModel,
                    onOpenCart = { destination = AppScreen.Cart.name }
                )
                AppScreen.Cart -> CartScreen(
                    cartViewModel = cartViewModel,
                    onBack = { destination = AppScreen.Home.name },
                    onCheckout = { destination = AppScreen.Checkout.name }
                )
                AppScreen.Checkout -> CheckoutScreen(
                    cartViewModel = cartViewModel,
                    onBack = { destination = AppScreen.Cart.name },
                    onOrderPlaced = { details ->
                        orderDetails = details
                        destination = AppScreen.OrderSuccess.name
                    }
                )
                AppScreen.OrderSuccess -> OrderSuccessScreen(
                    details = orderDetails,
                    onContinueShopping = { destination = AppScreen.Home.name }
                )
            }
        }
    }
}

@Composable
private fun BottomNavBar(
    currentScreen: AppScreen,
    cartCount: Int,
    onNavigate: (AppScreen) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentScreen == AppScreen.Home,
            onClick = { onNavigate(AppScreen.Home) },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OceanBlue,
                selectedTextColor = OceanBlue,
                indicatorColor = MistBlue
            )
        )
        NavigationBarItem(
            selected = currentScreen == AppScreen.Cart || currentScreen == AppScreen.Checkout,
            onClick = { onNavigate(AppScreen.Cart) },
            icon = {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge { Text(cartCount.toString()) }
                        }
                    }
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                }
            },
            label = { Text("Cart") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OceanBlue,
                selectedTextColor = OceanBlue,
                indicatorColor = MistBlue
            )
        )
    }
}

@Composable
private fun LoginScreen(onLoggedIn: () -> Unit) {
    val context = LocalContext.current
    val validPhonePattern = Regex("^[6-9][0-9]{9}$")
    var phone by rememberSaveable { mutableStateOf("") }
    var otp by rememberSaveable { mutableStateOf("") }
    var isOtpSent by rememberSaveable { mutableStateOf(false) }
    var phoneError by rememberSaveable { mutableStateOf<String?>(null) }
    var otpError by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(SkyBlue, MaterialTheme.colorScheme.surface)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 6.dp
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_fruits),
                        contentDescription = null,
                        modifier = Modifier
                            .size(148.dp)
                            .padding(22.dp)
                    )
                }
                Text(
                    text = "Fresh groceries in minutes",
                    color = OceanBlue,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Welcome to Mini Grocery",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Log in to see live prices, delivery slots, and your cart",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { value ->
                        phone = value.filter(Char::isDigit).take(10)
                        phoneError = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isOtpSent,
                    label = { Text(stringResource(R.string.mobile_number)) },
                    leadingIcon = { Text("+91", fontWeight = FontWeight.Bold) },
                    singleLine = true,
                    isError = phoneError != null,
                    supportingText = phoneError?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    shape = RoundedCornerShape(8.dp)
                )

                if (isOtpSent) {
                    OutlinedTextField(
                        value = otp,
                        onValueChange = { value ->
                            otp = value.filter(Char::isDigit).take(4)
                            otpError = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(stringResource(R.string.enter_otp)) },
                        singleLine = true,
                        isError = otpError != null,
                        supportingText = otpError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(8.dp)
                    )
                }

                Button(
                    onClick = {
                        if (!isOtpSent) {
                            if (validPhonePattern.matches(phone)) {
                                isOtpSent = true
                                Toast.makeText(context, "OTP sent: 1234", Toast.LENGTH_SHORT).show()
                            } else {
                                phoneError = "Enter a valid 10-digit mobile number"
                            }
                        } else if (otp == "1234") {
                            onLoggedIn()
                        } else {
                            otpError = "Use the demo OTP 1234"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OceanBlue)
                ) {
                    Text(
                        text = if (isOtpSent) {
                            stringResource(R.string.verify_otp)
                        } else {
                            stringResource(R.string.send_otp)
                        },
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "By continuing, you agree to our Terms of Service & Privacy Policy",
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    homeViewModel: HomeViewModel,
    cartViewModel: CartViewModel,
    onOpenCart: () -> Unit
) {
    val products by homeViewModel.products.observeAsState(emptyList())
    val categories by homeViewModel.categories.observeAsState(emptyList())
    val selectedCategory by homeViewModel.selectedCategory.observeAsState("All")
    val searchQuery by homeViewModel.searchQuery.observeAsState("")
    val cartItems by cartViewModel.allCartItems.observeAsState(emptyList())
    val cartCount = cartItems.sumOf { it.quantity }
    val cartSubtotal = cartItems.sumOf { it.price * it.quantity }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var selectedOfferIndex by rememberSaveable { mutableStateOf(0) }

    if (selectedProduct != null) {
        val productInCart = cartItems.firstOrNull { it.id == selectedProduct!!.id }
        ProductDetailSheet(
            product = selectedProduct!!,
            cartItem = productInCart,
            onDismiss = { selectedProduct = null },
            onAddToCart = { product ->
                cartViewModel.addProduct(product)
                selectedProduct = null
            },
            onIncrease = { item ->
                cartViewModel.updateQuantity(item, item.quantity + 1)
            },
            onDecrease = { item ->
                cartViewModel.updateQuantity(item, item.quantity - 1)
            }
        )
    }

    Scaffold(
        topBar = {
            HomeHeader(
                searchQuery = searchQuery,
                cartCount = cartCount,
                onSearchChange = homeViewModel::searchProducts,
                onOpenCart = onOpenCart
            )
        },
        floatingActionButton = {
            if (cartCount > 0) {
                ExtendedFloatingActionButton(
                    onClick = onOpenCart,
                    icon = {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = null
                        )
                    },
                    text = { Text(stringResource(R.string.view_cart, cartCount)) },
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                DeliveryStatusCard(
                    itemCount = cartCount,
                    subtotal = cartSubtotal
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                PromoBanner(
                    offer = PromoOffers[selectedOfferIndex],
                    onClick = {
                        selectedOfferIndex = (selectedOfferIndex + 1) % PromoOffers.size
                    }
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                OfferSelector(
                    selectedIndex = selectedOfferIndex,
                    onOfferSelected = { selectedOfferIndex = it }
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionHeader(
                    title = stringResource(R.string.shop_by_category),
                    meta = "${products.size} fresh picks"
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { category ->
                        FilterChip(
                            selected = category == selectedCategory,
                            onClick = { homeViewModel.filterByCategory(category) },
                            label = { Text(category) }
                        )
                    }
                }
            }

            if (products.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Text(
                        text = stringResource(R.string.no_products_found),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                items(
                    count = products.size,
                    key = { index -> products[index].id }
                ) { index ->
                    val product = products[index]
                    ProductCard(
                        product = product,
                        cartItem = cartItems.firstOrNull { it.id == product.id },
                        onClick = { selectedProduct = product },
                        onAdd = { cartViewModel.addProduct(product) },
                        onIncrease = { item ->
                            cartViewModel.updateQuantity(item, item.quantity + 1)
                        },
                        onDecrease = { item ->
                            cartViewModel.updateQuantity(item, item.quantity - 1)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeHeader(
    searchQuery: String,
    cartCount: Int,
    onSearchChange: (String) -> Unit,
    onOpenCart: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Column {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Delivering in ${deliveryEtaMinutes(cartCount)} mins",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Home - Green Park, New Delhi",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = onOpenCart
                    ) {
                        Box(contentAlignment = Alignment.TopEnd) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Cart",
                                tint = if (cartCount > 0) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                            if (cartCount > 0) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondary,
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.padding(start = 16.dp)
                                ) {
                                    Text(
                                        text = cartCount.coerceAtMost(99).toString(),
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp),
                                        color = MaterialTheme.colorScheme.onSecondary,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
            SearchField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
            )
        }
    }
}

@Composable
private fun SearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = { Text(stringResource(R.string.search_hint)) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
private fun DeliveryStatusCard(
    itemCount: Int,
    subtotal: Double
) {
    val freeDeliveryTarget = 199.0
    val remaining = (freeDeliveryTarget - subtotal).coerceAtLeast(0.0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusPill(
                    icon = Icons.Default.AccessTime,
                    text = "${deliveryEtaMinutes(itemCount)} min delivery"
                )
                StatusPill(
                    icon = Icons.Default.Star,
                    text = "4.8 store rating"
                )
            }
            Text(
                text = if (remaining == 0.0) {
                    "Free delivery unlocked for this order"
                } else {
                    "Add ${CurrencyFormatter.rupees(remaining)} more for free delivery"
                },
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun StatusPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Surface(
        color = MistBlue,
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(15.dp),
                tint = OceanBlue
            )
            Text(
                text = text,
                color = AppBlack,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun PromoBanner(
    offer: PromoOffer,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(Modifier.fillMaxSize()) {
            RemoteImage(
                imageUrl = offer.imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                OceanBlue.copy(alpha = 0.82f),
                                OceanBlue.copy(alpha = 0.18f),
                                Color.Transparent
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = offer.label,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = OceanBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = offer.title,
                    color = Color.White,
                    fontSize = 24.sp,
                    lineHeight = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = offer.subtitle,
                    color = Color.White.copy(alpha = 0.92f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun OfferSelector(
    selectedIndex: Int,
    onOfferSelected: (Int) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(PromoOffers.size) { index ->
            val offer = PromoOffers[index]
            FilterChip(
                selected = index == selectedIndex,
                onClick = { onOfferSelected(index) },
                label = { Text(offer.label) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.LocalOffer,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            )
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    meta: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = meta,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ProductCard(
    product: Product,
    cartItem: CartItem?,
    onClick: () -> Unit,
    onAdd: () -> Unit,
    onIncrease: (CartItem) -> Unit,
    onDecrease: (CartItem) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box {
                RemoteImage(
                    imageUrl = product.imageUrl,
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(112.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(bottomEnd = 8.dp)
                ) {
                    Text(
                        text = productDealLabel(product),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = productUnit(product),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = SuccessTeal,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = "4.${8 - product.id % 3} - Fresh today",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = CurrencyFormatter.rupees(product.price),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = CurrencyFormatter.rupees(estimatedMrp(product.price)),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        textDecoration = TextDecoration.LineThrough
                    )
                }
                if (cartItem == null || cartItem.quantity <= 0) {
                    OutlinedButton(
                        onClick = onAdd,
                        modifier = Modifier
                            .width(74.dp)
                            .height(36.dp),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.add),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    QuantityStepper(
                        quantity = cartItem.quantity,
                        filled = true,
                        onIncrease = { onIncrease(cartItem) },
                        onDecrease = { onDecrease(cartItem) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductDetailSheet(
    product: Product,
    cartItem: CartItem?,
    onDismiss: () -> Unit,
    onAddToCart: (Product) -> Unit,
    onIncrease: (CartItem) -> Unit,
    onDecrease: (CartItem) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RemoteImage(
                imageUrl = product.imageUrl,
                contentDescription = product.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleLarge
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusPill(
                    icon = Icons.Default.Star,
                    text = "Quality checked"
                )
                StatusPill(
                    icon = Icons.Default.AccessTime,
                    text = "Ships in ${deliveryEtaMinutes(cartItem?.quantity ?: 0)} min"
                )
            }
            Surface(
                color = MistBlue,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = product.category,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    color = GrayDark,
                    fontSize = 12.sp
                )
            }
            Text(
                text = product.description,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider()
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = CurrencyFormatter.rupees(product.price),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${productDealLabel(product)} - ${productUnit(product)}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp
                    )
                }
                if (cartItem == null || cartItem.quantity <= 0) {
                    Button(
                        onClick = { onAddToCart(product) },
                        modifier = Modifier.height(52.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = null
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Add to Cart", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "In your cart",
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(6.dp))
                        QuantityStepper(
                            quantity = cartItem.quantity,
                            filled = true,
                            onIncrease = { onIncrease(cartItem) },
                            onDecrease = { onDecrease(cartItem) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CartScreen(
    cartViewModel: CartViewModel,
    onBack: () -> Unit,
    onCheckout: () -> Unit
) {
    val cartItems by cartViewModel.allCartItems.observeAsState(emptyList())
    val subtotal = cartItems.sumOf { it.price * it.quantity }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.your_cart),
                onBack = onBack
            )
        },
        bottomBar = {
            if (cartItems.isNotEmpty()) {
                BillSummary(
                    subtotal = subtotal,
                    buttonText = stringResource(R.string.proceed_to_checkout),
                    onButtonClick = onCheckout
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        if (cartItems.isEmpty()) {
            EmptyState(
                text = stringResource(R.string.cart_empty),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    CartDeliveryCard(
                        itemCount = cartItems.sumOf { it.quantity },
                        subtotal = subtotal
                    )
                }
                items(cartItems, key = { it.id }) { item ->
                    CartItemRow(
                        item = item,
                        onIncrease = { cartViewModel.updateQuantity(item, item.quantity + 1) },
                        onDecrease = { cartViewModel.updateQuantity(item, item.quantity - 1) },
                        onRemove = { cartViewModel.removeItem(item) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CartDeliveryCard(
    itemCount: Int,
    subtotal: Double
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = OfferBlue),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = null,
                    modifier = Modifier.padding(10.dp),
                    tint = OceanBlue
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = "Arrives in ${deliveryEtaMinutes(itemCount)} minutes",
                    fontWeight = FontWeight.Bold,
                    color = AppBlack
                )
                Text(
                    text = "${itemCount} item(s) - ${CurrencyFormatter.rupees(subtotal)} basket value",
                    color = GrayDark,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RemoteImage(
                imageUrl = item.imageUrl,
                contentDescription = item.name,
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp, end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = item.name,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(CurrencyFormatter.rupees(item.price))
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = stringResource(R.string.remove_item),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
            QuantityStepper(
                quantity = item.quantity,
                onIncrease = onIncrease,
                onDecrease = onDecrease
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CheckoutScreen(
    cartViewModel: CartViewModel,
    onBack: () -> Unit,
    onOrderPlaced: (OrderDetails) -> Unit
) {
    val cartItems by cartViewModel.allCartItems.observeAsState(emptyList())
    val total = cartItems.sumOf { it.price * it.quantity }
    val itemCount = cartItems.sumOf { it.quantity }
    var address by rememberSaveable { mutableStateOf("") }
    var addressError by rememberSaveable { mutableStateOf<String?>(null) }
    var paymentMethod by rememberSaveable { mutableStateOf(PaymentMethod.Cod) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.checkout),
                onBack = onBack
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    val trimmedAddress = address.trim()
                    when {
                        trimmedAddress.isBlank() -> {
                            addressError = "Please enter delivery address"
                        }
                        itemCount == 0 -> {
                            addressError = "Add items to cart before placing an order"
                        }
                        else -> {
                            val details = OrderDetails(
                                orderTotal = CurrencyFormatter.rupees(total),
                                itemCount = itemCount,
                                paymentMethod = paymentMethod.label,
                                deliveryAddress = trimmedAddress
                            )
                            cartViewModel.clearCart()
                            onOrderPlaced(details)
                        }
                    }
                },
                enabled = cartItems.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(stringResource(R.string.place_order), fontWeight = FontWeight.Bold)
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                CheckoutInfoCard(
                    itemCount = itemCount,
                    total = total
                )
            }
            item {
                FormTitle(stringResource(R.string.delivery_address))
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = address,
                    onValueChange = {
                        address = it
                        addressError = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(stringResource(R.string.address_hint)) },
                    minLines = 3,
                    maxLines = 4,
                    isError = addressError != null,
                    supportingText = addressError?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    shape = RoundedCornerShape(8.dp)
                )
            }
            item {
                FormTitle(stringResource(R.string.payment_method))
                Spacer(Modifier.height(8.dp))
                PaymentMethodOption(
                    label = PaymentMethod.Cod.label,
                    selected = paymentMethod == PaymentMethod.Cod,
                    onClick = { paymentMethod = PaymentMethod.Cod }
                )
                PaymentMethodOption(
                    label = PaymentMethod.Online.label,
                    selected = paymentMethod == PaymentMethod.Online,
                    onClick = { paymentMethod = PaymentMethod.Online }
                )
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = OfferBlue),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = stringResource(
                            R.string.checkout_order_total,
                            itemCount,
                            CurrencyFormatter.rupees(total)
                        ),
                        modifier = Modifier.padding(16.dp),
                        color = AppBlack,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun CheckoutInfoCard(
    itemCount: Int,
    total: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Column(Modifier.weight(1f)) {
                Text(
                    text = "Reviewing your basket",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$itemCount item(s) ready for ${CurrencyFormatter.rupees(total)}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            }
            StatusPill(
                icon = Icons.Default.AccessTime,
                text = "${deliveryEtaMinutes(itemCount)} min"
            )
        }
    }
}

@Composable
private fun OrderSuccessScreen(
    details: OrderDetails?,
    onContinueShopping: () -> Unit
) {
    val orderId = rememberSaveable { Random.nextInt(100000, 999999).toString() }
    val safeDetails = details ?: OrderDetails(
        orderTotal = CurrencyFormatter.rupees(0.0),
        itemCount = 0,
        paymentMethod = stringResource(R.string.cod),
        deliveryAddress = ""
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(IceBlue, MaterialTheme.colorScheme.surface)
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(72.dp))
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.secondary
        )
        Spacer(Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.order_success),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.order_id, orderId),
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(
                R.string.order_summary,
                safeDetails.itemCount,
                safeDetails.orderTotal,
                safeDetails.paymentMethod,
                safeDetails.deliveryAddress
            ),
            modifier = Modifier.fillMaxWidth(),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.estimated_delivery),
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.weight(1f))
        Button(
            onClick = onContinueShopping,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = OceanBlue,
                contentColor = Color.White
            )
        ) {
            Text(stringResource(R.string.continue_shopping), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun QuantityStepper(
    quantity: Int,
    filled: Boolean = false,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    val containerColor = if (filled) OceanBlue else MistBlue
    val contentColor = if (filled) Color.White else OceanBlue

    Row(
        modifier = Modifier
            .height(38.dp)
            .clip(RoundedCornerShape(19.dp))
            .background(containerColor)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onDecrease,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Remove,
                contentDescription = "Decrease",
                tint = contentColor,
                modifier = Modifier.size(18.dp)
            )
        }
        Text(
            text = quantity.toString(),
            modifier = Modifier.width(24.dp),
            color = contentColor,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        IconButton(
            onClick = onIncrease,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Increase",
                tint = contentColor,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppTopBar(
    title: String,
    onBack: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
private fun BillSummary(
    subtotal: Double,
    buttonText: String,
    onButtonClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.bill_summary),
                style = MaterialTheme.typography.titleMedium
            )
            BillRow(
                label = stringResource(R.string.item_total),
                value = CurrencyFormatter.rupees(subtotal)
            )
            BillRow(
                label = stringResource(R.string.delivery_charges),
                value = stringResource(R.string.free),
                valueColor = SuccessTeal
            )
            HorizontalDivider()
            BillRow(
                label = stringResource(R.string.grand_total),
                value = CurrencyFormatter.rupees(subtotal),
                emphasized = true,
                valueColor = MaterialTheme.colorScheme.primary
            )
            Button(
                onClick = onButtonClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(buttonText, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun BillRow(
    label: String,
    value: String,
    emphasized: Boolean = false,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontWeight = if (emphasized) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            color = valueColor,
            fontWeight = if (emphasized) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun PaymentMethodOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = null
        )
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}

@Composable
private fun EmptyState(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun FormTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
private fun RemoteImage(
    imageUrl: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    AsyncImage(
        model = ImageRequest.Builder(context)
            .data(imageUrl)
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        modifier = modifier,
        placeholder = painterResource(R.drawable.ic_launcher_foreground),
        error = painterResource(R.drawable.ic_launcher_foreground),
        contentScale = contentScale
    )
}

private fun CartViewModel.addProduct(product: Product) {
    addToCart(
        CartItem(
            id = product.id,
            name = product.name,
            price = product.price,
            imageUrl = product.imageUrl,
            quantity = 1
        )
    )
}

private data class PromoOffer(
    val label: String,
    val title: String,
    val subtitle: String,
    val imageUrl: String
)

private val PromoOffers = listOf(
    PromoOffer(
        label = "Fresh Drop",
        title = "Morning fruits\npicked today",
        subtitle = "Tap to browse next live offer",
        imageUrl = "https://images.unsplash.com/photo-1619566636858-adb3ef26403b?w=800&q=80"
    ),
    PromoOffer(
        label = "Dairy Run",
        title = "Milk, paneer\nand eggs in 12 min",
        subtitle = "Cold chain delivery from nearby stores",
        imageUrl = "https://images.unsplash.com/photo-1528750951167-53d445cac8d9?w=800&q=80"
    ),
    PromoOffer(
        label = "Bakery Save",
        title = "Breakfast basket\nfrom Rs 99",
        subtitle = "Bread, butter, jam and more",
        imageUrl = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=800&q=80"
    )
)

private fun deliveryEtaMinutes(itemCount: Int): Int = (10 + itemCount).coerceIn(10, 18)

private fun estimatedMrp(price: Double): Double = price * 1.15

private fun productDealLabel(product: Product): String = when (product.category) {
    "Fruits" -> "12% OFF"
    "Dairy" -> "Fresh"
    "Bakery" -> "Today"
    else -> "Best Price"
}

private fun productUnit(product: Product): String = when {
    product.name.contains("Milk", ignoreCase = true) -> "1 L pack"
    product.name.contains("Egg", ignoreCase = true) -> "Pack of 6"
    product.name.contains("Bread", ignoreCase = true) -> "400 g loaf"
    product.name.contains("Paneer", ignoreCase = true) -> "200 g pack"
    product.category == "Fruits" -> "500 g pack"
    product.category == "Vegetables" -> "1 kg pack"
    else -> "1 unit"
}

private enum class AppScreen {
    Login,
    Home,
    Cart,
    Checkout,
    OrderSuccess
}

private enum class PaymentMethod(val label: String) {
    Cod("Cash on Delivery"),
    Online("Online Payment")
}

data class OrderDetails(
    val orderTotal: String,
    val itemCount: Int,
    val paymentMethod: String,
    val deliveryAddress: String
)

private val OrderDetailsSaver = Saver<OrderDetails?, List<Any>>(
    save = { details ->
        details?.let {
            listOf(
                it.orderTotal,
                it.itemCount,
                it.paymentMethod,
                it.deliveryAddress
            )
        }
    },
    restore = { saved ->
        OrderDetails(
            orderTotal = saved[0] as String,
            itemCount = saved[1] as Int,
            paymentMethod = saved[2] as String,
            deliveryAddress = saved[3] as String
        )
    }
)

@Preview(name = "Login", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun LoginScreenPreview() {
    GroceryPreview {
        LoginScreen(onLoggedIn = {})
    }
}

@Preview(name = "Home", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    GroceryPreview {
        HomePreviewContent()
    }
}

@Preview(name = "Cart", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CartScreenPreview() {
    GroceryPreview {
        CartPreviewContent()
    }
}

@Preview(name = "Checkout", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CheckoutScreenPreview() {
    GroceryPreview {
        CheckoutPreviewContent()
    }
}

@Preview(name = "Order Success", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OrderSuccessScreenPreview() {
    GroceryPreview {
        OrderSuccessScreen(
            details = PreviewOrderDetails,
            onContinueShopping = {}
        )
    }
}

@Composable
private fun GroceryPreview(content: @Composable () -> Unit) {
    MiniGroceryAppTheme(darkTheme = false) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomePreviewContent() {
    val cartCount = PreviewCartItems.sumOf { it.quantity }
    val subtotal = PreviewCartItems.sumOf { it.price * it.quantity }

    Scaffold(
        topBar = {
            HomeHeader(
                searchQuery = "fresh",
                cartCount = cartCount,
                onSearchChange = {},
                onOpenCart = {}
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {},
                icon = {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = null
                    )
                },
                text = { Text(stringResource(R.string.view_cart, cartCount)) },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                DeliveryStatusCard(
                    itemCount = cartCount,
                    subtotal = subtotal
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                PromoBanner(
                    offer = PromoOffers.first(),
                    onClick = {}
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                OfferSelector(
                    selectedIndex = 0,
                    onOfferSelected = {}
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                SectionHeader(
                    title = stringResource(R.string.shop_by_category),
                    meta = "${PreviewProducts.size} fresh picks"
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(PreviewCategories) { category ->
                        FilterChip(
                            selected = category == "Fruits",
                            onClick = {},
                            label = { Text(category) }
                        )
                    }
                }
            }

            items(
                count = PreviewProducts.size,
                key = { index -> PreviewProducts[index].id }
            ) { index ->
                val product = PreviewProducts[index]
                ProductCard(
                    product = product,
                    cartItem = PreviewCartItems.firstOrNull { it.id == product.id },
                    onClick = {},
                    onAdd = {},
                    onIncrease = {},
                    onDecrease = {}
                )
            }
        }
    }
}

@Composable
private fun CartPreviewContent() {
    val subtotal = PreviewCartItems.sumOf { it.price * it.quantity }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.your_cart),
                onBack = {}
            )
        },
        bottomBar = {
            BillSummary(
                subtotal = subtotal,
                buttonText = stringResource(R.string.proceed_to_checkout),
                onButtonClick = {}
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                CartDeliveryCard(
                    itemCount = PreviewCartItems.sumOf { it.quantity },
                    subtotal = subtotal
                )
            }
            items(PreviewCartItems, key = { it.id }) { item ->
                CartItemRow(
                    item = item,
                    onIncrease = {},
                    onDecrease = {},
                    onRemove = {}
                )
            }
        }
    }
}

@Composable
private fun CheckoutPreviewContent() {
    val total = PreviewCartItems.sumOf { it.price * it.quantity }
    val itemCount = PreviewCartItems.sumOf { it.quantity }

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.checkout),
                onBack = {}
            )
        },
        bottomBar = {
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(stringResource(R.string.place_order), fontWeight = FontWeight.Bold)
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                CheckoutInfoCard(
                    itemCount = itemCount,
                    total = total
                )
            }
            item {
                FormTitle(stringResource(R.string.delivery_address))
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = "Flat 12, Green Park, New Delhi",
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(stringResource(R.string.address_hint)) },
                    minLines = 3,
                    maxLines = 4,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    shape = RoundedCornerShape(8.dp)
                )
            }
            item {
                FormTitle(stringResource(R.string.payment_method))
                Spacer(Modifier.height(8.dp))
                PaymentMethodOption(
                    label = PaymentMethod.Cod.label,
                    selected = true,
                    onClick = {}
                )
                PaymentMethodOption(
                    label = PaymentMethod.Online.label,
                    selected = false,
                    onClick = {}
                )
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = OfferBlue),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = stringResource(
                            R.string.checkout_order_total,
                            itemCount,
                            CurrencyFormatter.rupees(total)
                        ),
                        modifier = Modifier.padding(16.dp),
                        color = AppBlack,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

private val PreviewCategories = listOf("All", "Fruits", "Vegetables", "Dairy", "Bakery")

private val PreviewProducts = listOf(
    Product(
        id = 1,
        name = "Fresh Bananas",
        description = "Rich in potassium",
        price = 50.0,
        imageUrl = "https://images.unsplash.com/photo-1571771894821-ad990241094d?w=500&q=80",
        category = "Fruits"
    ),
    Product(
        id = 2,
        name = "Red Apples",
        description = "Sweet and crunchy",
        price = 120.0,
        imageUrl = "https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?w=500&q=80",
        category = "Fruits"
    ),
    Product(
        id = 3,
        name = "Fresh Milk",
        description = "1 Litre",
        price = 60.0,
        imageUrl = "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=500&q=80",
        category = "Dairy"
    ),
    Product(
        id = 5,
        name = "Brown Bread",
        description = "Whole wheat",
        price = 40.0,
        imageUrl = "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=500&q=80",
        category = "Bakery"
    )
)

private val PreviewCartItems = listOf(
    CartItem(
        id = 1,
        name = "Fresh Bananas",
        price = 50.0,
        imageUrl = "https://images.unsplash.com/photo-1571771894821-ad990241094d?w=500&q=80",
        quantity = 2
    ),
    CartItem(
        id = 3,
        name = "Fresh Milk",
        price = 60.0,
        imageUrl = "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=500&q=80",
        quantity = 1
    )
)

private val PreviewOrderDetails = OrderDetails(
    orderTotal = CurrencyFormatter.rupees(160.0),
    itemCount = 3,
    paymentMethod = PaymentMethod.Cod.label,
    deliveryAddress = "Flat 12, Green Park, New Delhi"
)
