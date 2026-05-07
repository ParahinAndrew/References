package org.imageni.core.components.ui.components

import android.R.attr.colorBackground
import android.R.attr.maxLines
import android.R.attr.minLines
import android.R.attr.value
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.imageni.core.components.ui.theme.ImageniTheme

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    borderSize: Dp = 1.dp,
    corners: Dp = 8.dp,
    minLines: Int = 1,
    maxLines: Int = 1,
) {
    val colors = MaterialTheme.colorScheme

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        textStyle = MaterialTheme.typography.bodySmall.copy(
            color = colors.onSurface
        ),
        shape = RoundedCornerShape(corners),
        minLines = minLines,
        maxLines = maxLines,
        placeholder = {
            placeholder?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        },
        trailingIcon = trailingIcon,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = colors.surface,
            unfocusedContainerColor = colors.surface,

            focusedTextColor = colors.onSurface,
            unfocusedTextColor = colors.onSurface,

            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.outline,
            disabledBorderColor = colors.outlineVariant,

            cursorColor = colors.primary,

            focusedTrailingIconColor = colors.onSurfaceVariant,
            unfocusedTrailingIconColor = colors.onSurfaceVariant,

            focusedPlaceholderColor = colors.onSurfaceVariant,
            unfocusedPlaceholderColor = colors.onSurfaceVariant
        )
    )
}


@Preview(showBackground = false)
@Composable
fun AppTextFieldPreview() {
    ImageniTheme (darkTheme = false) {
        var text1 by remember { mutableStateOf("") }
        var text2 by remember { mutableStateOf("Имя пользователя") }
        var text3 by remember { mutableStateOf("example@email.com") }
        var text4 by remember { mutableStateOf("Пароль") }
        var text5 by remember { mutableStateOf("Многострочный\nтекст\nдля\nдемонстрации") }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Пустое поле с placeholder
            AppTextField(
                value = text1,
                onValueChange = { text1 = it },
                placeholder = "Введите текст..."
            )

            // Поле с текстом
            AppTextField(
                value = text2,
                onValueChange = { text2 = it },
                placeholder = "Имя"
            )

            // Поле с границей
            AppTextField(
                value = text3,
                onValueChange = { text3 = it },
                placeholder = "Email",
                borderSize = 1.dp
            )

            // Поле с иконкой
            AppTextField(
                value = text4,
                onValueChange = { text4 = it },
                placeholder = "Пароль",
                borderSize = 1.dp
            )

            // Поле с числовым вводом
            AppTextField(
                value = "12345",
                onValueChange = {},
                placeholder = "Количество",
                keyboardType = KeyboardType.Number,
                borderSize = 1.dp
            )

            // Многострочное поле
            AppTextField(
                value = text5,
                onValueChange = { text5 = it },
                placeholder = "Описание",
                minLines = 3,
                maxLines = 5,
                borderSize = 1.dp
            )

            // Поле с ошибкой (пример с красной рамкой)
            AppTextField(
                value = "",
                onValueChange = {},
                placeholder = "Обязательное поле",
                borderSize = 2.dp,
                modifier = Modifier.border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.error,
                    shape = RoundedCornerShape(8.dp)
                )
            )

            // Отключенное поле (имитация)
            AppTextField(
                value = "Отключенное поле",
                onValueChange = {},
                placeholder = "Неактивно",
                borderSize = 1.dp,
                modifier = Modifier.alpha(0.6f)
            )
        }
    }
}

@Preview(showBackground = false, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppTextFieldDarkPreview() {
    ImageniTheme(darkTheme = true) {
        var text by remember { mutableStateOf("Текст в темной теме") }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AppTextField(
                    value = text,
                    onValueChange = { text = it },
                    placeholder = "Поиск...",
                    borderSize = 1.dp
                )

                AppTextField(
                    value = "user@domain.com",
                    onValueChange = {},
                    placeholder = "Email",
                    keyboardType = KeyboardType.Email,
                    borderSize = 1.dp
                )

                AppTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = "Многострочный текст в темной теме",
                    minLines = 2,
                    maxLines = 4,
                    borderSize = 1.dp
                )
            }
        }
    }
}