package com.example.fooddelivery.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fooddelivery.data.OrderData
import com.example.fooddelivery.data.OrderState
import com.example.fooddelivery.data.ProductDescriptionData
import com.example.fooddelivery.data.ProductFlavorData
import com.example.fooddelivery.data.ProductFlavorState
import com.example.fooddelivery.data.ProductNutritionData
import com.example.fooddelivery.data.ProductNutritionState
import com.example.fooddelivery.data.ProductPreviewState
import com.example.fooddelivery.ui.screens.components.FlavorSection
import com.example.fooddelivery.ui.screens.components.OrderActionBar
import com.example.fooddelivery.ui.screens.components.ProductDescriptionSection
import com.example.fooddelivery.ui.screens.components.ProductNutritionSection
import com.example.fooddelivery.ui.screens.components.ProductPreviewSection

@Composable
fun ProductDetailScreen(
    modifier: Modifier = Modifier,
    state: ProductPreviewState = ProductPreviewState(),
    productFlavors: List<ProductFlavorState> = ProductFlavorData,
    productNutrition: ProductNutritionState = ProductNutritionData,
    productDescription: String = ProductDescriptionData,
    orderState: OrderState = OrderData,
    onAddItemClicked: () -> Unit = {},
    onRemoveItemClicked: () -> Unit = {},
    onCheckOutClicked: () -> Unit = {}
){
    val scrollableState = rememberScrollState()

    Column(
        modifier = modifier.verticalScroll(scrollableState)
    ) {
        ProductPreviewSection(
            state = state
        )
        Spacer(Modifier.height(16.dp))
        FlavorSection(
            data = productFlavors,
        )
        Spacer(Modifier.height(16.dp))
        ProductNutritionSection(
            state = productNutrition
        )
        Spacer(Modifier.height(32.dp))
        ProductDescriptionSection(productDescription = productDescription
        , modifier = Modifier
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
                .padding(bottom = 60.dp)
        )
        OrderActionBar(
            state = orderState,
            onAddItemClicked = onAddItemClicked,
            onRemoveItemClicked = onRemoveItemClicked,
            onCheckOutClicked = onCheckOutClicked,
            modifier = Modifier
                .navigationBarsPadding()
                .padding(
                    horizontal = 10.dp,
                    vertical = 8.dp,
                ).padding(bottom = 10.dp)
        )
    }
}