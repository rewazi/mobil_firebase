package com.example.myapplication.ui.components

import android.widget.NumberPicker
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.FieldBackground
import com.example.myapplication.ui.theme.FieldBorder
import com.example.myapplication.ui.theme.FieldPlaceholder

object InputFieldTokens{
    val borderRadius: Dp = 6.dp
    val borderWith: Dp = 1.dp
    val paddingHorizontal: Dp = 12.dp
    val paddingVertical: Dp = 4.dp
    val fieldHeight: Dp =36.dp
}

@Composable
fun AppTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false

){
    Box(
        modifier = modifier.fillMaxWidth().background
            (color =  FieldBackground,
            shape = RoundedCornerShape(
                InputFieldTokens.borderRadius)
        ).border(
            width = InputFieldTokens.borderWith,
            color = FieldBorder,
            shape = RoundedCornerShape(InputFieldTokens.borderRadius)
        )
            .padding(
                horizontal = InputFieldTokens.paddingHorizontal,
                vertical = InputFieldTokens.paddingVertical
            )
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            visualTransformation = if (isPassword){
                PasswordVisualTransformation()
            } else{
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType =  if (isPassword) KeyboardType.Password else KeyboardType.Text

            ),
            decorationBox = { innerTextField ->
                if (value.isEmpty()){
                    Text(
                        text = placeholder,
                        color = FieldPlaceholder,
                    )
                }
                innerTextField

            }
        )
    }
}