package com.example.a206721fengbodalzwan_lab03

// ================== Android 基础 ==================
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

// ================== Compose 动画 ==================
import androidx.compose.animation.animateContentSize // ⭐ 用于内容展开/收缩动画

// ================== UI组件 ==================
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape

// ================== Material3 组件 ==================
import androidx.compose.material3.*

// ================== Compose 状态管理 ==================
import androidx.compose.runtime.*

// ================== UI工具 ==================
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.a206721fengbodalzwan_lab03.ui.theme.A206721FENGBODALzwan_Lab03Theme


// ======================================================
// ================== ⭐ 程序入口 Activity ==================
// ======================================================
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 👉 让应用内容延伸到状态栏（全屏沉浸式 UI）
        enableEdgeToEdge()

        setContent {

            // ======================================================
            // ⭐ Theme（Lab3核心重点）
            // 👉 所有颜色 / 字体 / 风格统一管理
            // ======================================================
            A206721FENGBODALzwan_Lab03Theme {

                // ======================================================
                // Scaffold = 页面“骨架结构”
                // 👉 类似：顶部栏 + 内容区 + 底部栏结构
                // ======================================================
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // 👉 innerPadding 防止被系统UI遮挡
                    EtiqaUI(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


// ======================================================
// ================== ⭐ 主界面 UI ==================
// ======================================================
@Preview(showBackground = true)
@Composable
fun EtiqaUI(modifier: Modifier = Modifier) {

    // ======================================================
    // ⭐ 状态管理（Lab2核心 + Lab3继续使用）
    // remember = 记住状态（不会重置）
    // mutableStateOf = 可变状态
    // ======================================================

    var name by remember { mutableStateOf("") }

    // 👉 greeting 是动态UI文本，会随着点击按钮变化
    var greeting by remember { mutableStateOf("Hello 👋") }

    Column(
        modifier = modifier
            .fillMaxSize()

            // ⭐ 使用 Theme 背景色（统一风格）
            .background(MaterialTheme.colorScheme.background)
    ) {

        // ======================================================
        // ⭐ 顶部区域（Header）
        // ======================================================
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)

                // ⭐ 渐变背景（Theme颜色）
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                )
                .padding(20.dp)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // ======================================================
                // ⭐ 顶部信息行（Row = 横向布局）
                // ======================================================
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(modifier = Modifier.weight(1f)) {

                        // ⭐ 动态文本（会随点击改变）
                        Text(
                            text = greeting,
                            color = MaterialTheme.colorScheme.onPrimary
                        )

                        Text(
                            "Welcome Back",
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontSize = 22.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // ======================================================
                        // ⭐ 输入 + 按钮交互区域（重点交互）
                        // ======================================================
                        Row(verticalAlignment = Alignment.CenterVertically) {

                            // ⭐ TextField = 输入框
                            TextField(
                                value = name,

                                // 👉 用户输入时实时更新状态
                                onValueChange = { name = it },

                                placeholder = { Text("Enter your name") },
                                singleLine = true,

                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            // ⭐ Button点击事件（核心交互）
                            Button(onClick = {

                                // 👉 点击后更新 UI 状态
                                greeting = "Welcome back, $name"
                            }) {
                                Text("Submit")
                            }
                        }
                    }

                    // ======================================================
                    // ⭐ 头像图片
                    // ======================================================
                    Image(
                        painter = painterResource(R.drawable.ff43f9dff1f0025ce0c4fdd62b294435),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(50)) // 圆形头像
                    )
                }

                // ======================================================
                // ⭐ 搜索框（假UI + 点击交互）
                // ======================================================
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .clip(RoundedCornerShape(25.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .clickable { } // 👉 点击事件（目前为空）
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        "Search services...",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ======================================================
        // ⭐ Card（Lab3重点 UI 组件）
        // ======================================================
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape = RoundedCornerShape(16.dp), // ⭐ 圆角

            elevation = CardDefaults.cardElevation(4.dp) // ⭐ 阴影
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                // ⭐ 第一行菜单
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    MenuItem("Appointment", R.drawable._aae8dce4b2624b37ad3b6b6b5180fcb)
                    MenuItem("Consult", R.drawable._c76ab1a6b413a895e2344e5c12a821a)
                    MenuItem("Report", R.drawable.d3f959852498da2336a85a5be6bb44bb)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ⭐ 第二行菜单
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    MenuItem("Records", R.drawable._f6a8d1fc0e2ebb5529b7c967ca1ef57)
                    MenuItem("Doctor", R.drawable.e2cbc7f81119815895c059a5b549be6f)
                    MenuItem("More", R.drawable.c57c91738d01b5c1d9b49f03a4435397)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ======================================================
        // ⭐ 推荐标题
        // ======================================================
        Text(
            "Recommended",
            fontSize = 18.sp,
            modifier = Modifier.padding(start = 24.dp, bottom = 8.dp)
        )

        // ⭐ 图片数据列表
        val bannerIds = listOf(
            R.drawable._24d4bbd09c7ccf540c98a491a0c8f78,
            R.drawable._751a39c30de03ab5ce9a536d6c855bf,
            R.drawable._e4e4118c61c926e34db5f13770df259,
            R.drawable._136e354abc632e157839ec4d46d8e72,
            R.drawable._97b73fd6173bed154cc0c68f166ca11,
            R.drawable.c41b87c014c79c9101cc91a3066913ab
        )

        // ======================================================
        // ⭐ LazyVerticalGrid（列表网格）
        // 👉 2列图片瀑布流
        // ======================================================
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            items(bannerIds) { id ->

                Image(
                    painter = painterResource(id = id),
                    contentDescription = "Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { } // ⭐ 图片点击事件
                )
            }
        }

        // ======================================================
        // ⭐ 底部导航栏
        // ======================================================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomMenuItem("Home", R.drawable._028f87bbd01c31181d928e70c609e92)
            BottomMenuItem("Policy", R.drawable._66c516a855fa5105d3f3a491ed75787)
            BottomMenuItem("Help", R.drawable._bfaa8c5ff8782b4eb219c64d8bf1070)
            BottomMenuItem("Msg", R.drawable._58a5311f166b23574c93883de8edd3a)
            BottomMenuItem("Profile", R.drawable.fe75bfb1ef0b96679f7715460c74c780)
        }
    }
}


// ======================================================
// ⭐ MenuItem（带动画 + 点击展开）
// ======================================================
@Composable
fun MenuItem(title: String, iconId: Int) {

    // ⭐ 控制展开/收起状态
    var expanded by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier

            // ⭐ 点击切换状态（交互核心）
            .clickable { expanded = !expanded }

            // ⭐ 动画：内容变化时平滑过渡
            .animateContentSize()
    ) {

        Image(
            painter = painterResource(id = iconId),
            contentDescription = title,
            modifier = Modifier.size(50.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(title, fontSize = 12.sp)

        // ⭐ 条件显示（展开才显示）
        if (expanded) {
            Text("More  $title", fontSize = 10.sp)
        }
    }
}


// ======================================================
// ⭐ 底部菜单组件
// ======================================================
@Composable
fun BottomMenuItem(title: String, iconId: Int) {

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Image(
            painter = painterResource(id = iconId),
            contentDescription = title,
            modifier = Modifier
                .size(24.dp)
                .clickable { }
        )

        Text(title, fontSize = 12.sp)
    }
}