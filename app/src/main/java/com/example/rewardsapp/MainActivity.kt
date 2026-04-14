package com.example.rewardsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RewardsApp()
            }
        }
    }
}

data class RewardItem(
    val id: String,
    val name: String,
    val points: Int,
    val emoji: String,
    val category: String
)

private val rewardSections = listOf(
    30 to listOf(
        "卡通贴纸包" to "🎨", "铅笔一支" to "✏️", "橡皮擦" to "🧽", "迷你笔记本" to "📒", "彩色便利贴" to "📝",
        "转笔刀" to "✂️", "泡泡水" to "🫧", "小印章" to "🔖", "卡通书签" to "📚", "涂色纸一套" to "🖍️",
        "迷你拼图" to "🧩", "发夹/发圈" to "🎀", "小尺子" to "📏", "儿童纹身贴" to "⭐", "折纸一包" to "📄",
        "手指玩偶" to "🧸", "小弹力球" to "⚽", "蜡笔两支" to "🖍️", "迷你沙漏" to "⏳", "奖励徽章" to "🏅"
    ),
    50 to listOf(
        "小汽车玩具" to "🚗", "迷你积木包" to "🧱", "彩色中性笔" to "🖊️", "DIY手工包" to "🛠️", "小水杯" to "🥤",
        "迷你手电筒" to "🔦", "儿童袜子" to "🧦", "卡通饭勺" to "🥄", "小收纳盒" to "📦", "故事书一本" to "📘",
        "跳绳" to "🤸", "拼图盒" to "🧩", "小恐龙模型" to "🦖", "泡泡机" to "🫧", "迷你玩偶" to "🧸",
        "手工剪纸包" to "✂️", "卡通毛巾" to "🧺", "彩泥一盒" to "🌈", "折叠扇子" to "🪭", "磁性贴一套" to "🧲"
    ),
    100 to listOf(
        "大号积木包" to "🧱", "遥控小车" to "🚙", "儿童绘本" to "📚", "文具礼盒" to "🎁", "卡通水壶" to "🍼",
        "益智棋盘" to "♟️", "玩具飞机" to "✈️", "拼装机器人" to "🤖", "彩笔套装" to "🖍️", "小背包" to "🎒",
        "毛绒挂件" to "🧸", "儿童餐盒" to "🍱", "拼图进阶版" to "🧩", "迷你篮球" to "🏀", "沙滩玩具组" to "🏖️",
        "画画本套装" to "🎨", "磁力片小套装" to "🧲", "儿童雨伞" to "☂️", "小夜灯" to "💡", "玩具工具箱" to "🧰"
    ),
    200 to listOf(
        "中号毛绒玩具" to "🧸", "大套装积木" to "🧱", "儿童篮球" to "🏀", "精美故事书套装" to "📚", "创意画板" to "🖼️",
        "遥控飞机" to "🛩️", "滑板车小配件" to "🛴", "儿童帽子" to "🧢", "拼装赛车" to "🏎️", "磁力片大套装" to "🧲",
        "卡通午睡毯" to "🛏️", "学习计时器" to "⏰", "玩具厨房套装" to "🍳", "恐龙模型套装" to "🦕", "玩具医生包" to "🩺",
        "儿童保温杯" to "🥤", "彩泥豪华套装" to "🌈", "拼图礼盒" to "🎁", "手工串珠礼盒" to "📿", "儿童护眼灯" to "💡"
    )
).map { (points, items) ->
    points to items.mapIndexed { index, (name, emoji) ->
        RewardItem(
            id = "${points}_$index",
            name = name,
            points = points,
            emoji = emoji,
            category = when (points) {
                30 -> "文具小礼物"
                50 -> "玩具与学习用品"
                100 -> "进阶奖励"
                else -> "大礼包奖励"
            }
        )
    }
}

@Composable
fun RewardsApp() {
    val snackBarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var selectedPoints by rememberSaveable { mutableStateOf(30) }
    val redeemedIds = remember { mutableStateListOf<String>() }

    val sectionItems = rewardSections.first { it.first == selectedPoints }.second

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("儿童积分兑换乐园", fontWeight = FontWeight.Bold)
                        Text("点击奖品即可登记兑换", fontSize = 12.sp, color = Color(0xFF666666))
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackBarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFFFFF7E8), Color(0xFFFFF0F6), Color(0xFFF0F8FF))
                    )
                )
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                SummaryCard(redeemedCount = redeemedIds.size)
            }
            item {
                RulesCard()
            }
            item {
                SectionTabs(selectedPoints = selectedPoints, onSelected = { selectedPoints = it })
            }
            item {
                Text(
                    text = "${selectedPoints}分档 · 共 ${sectionItems.size} 个奖品",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                )
            }
            items(sectionItems, key = { it.id }) { item ->
                RewardCard(
                    item = item,
                    redeemed = redeemedIds.contains(item.id),
                    onRedeem = {
                        if (!redeemedIds.contains(item.id)) {
                            redeemedIds.add(item.id)
                            scope.launch {
                                snackBarHostState.showSnackbar("已登记兑换：${item.name}（${item.points}分）")
                            }
                        } else {
                            redeemedIds.remove(item.id)
                            scope.launch {
                                snackBarHostState.showSnackbar("已取消兑换：${item.name}")
                            }
                        }
                    }
                )
            }
            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}

@Composable
fun SummaryCard(redeemedCount: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFE4B5)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFFE67E22))
                }
                Column {
                    Text("努力就有奖励", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("已登记兑换 $redeemedCount 个奖品", color = Color(0xFF666666))
                }
            }
            Text("完成学习、作业、阅读、整理房间等都可以获得积分。攒够积分后，就来挑选喜欢的礼物。")
        }
    }
}

@Composable
fun RulesCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("积分规则", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            RuleRow("1", "完成学习任务、家庭作业、阅读、练字、整理房间等可以获得积分。")
            RuleRow("2", "切换 30 / 50 / 100 / 200 分档，查看对应奖品。")
            RuleRow("3", "点击“立即兑换”即可登记，再点一次可取消。")
            RuleRow("4", "这个版本根据你提供的兑奖表内容制作。")
        }
    }
}

@Composable
fun RuleRow(index: String, text: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFF1CC)),
            contentAlignment = Alignment.Center
        ) {
            Text(index, color = Color(0xFF8A5A00), fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
        Text(text = text, modifier = Modifier.weight(1f), color = Color(0xFF444444))
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun SectionTabs(selectedPoints: Int, onSelected: (Int) -> Unit) {
    val options = listOf(30, 50, 100, 200)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEach { points ->
            FilterChip(
                selected = selectedPoints == points,
                onClick = { onSelected(points) },
                label = { Text("${points}分") }
            )
        }
    }
}

@Composable
fun RewardCard(item: RewardItem, redeemed: Boolean, onRedeem: () -> Unit) {
    val icon = when (item.points) {
        30 -> Icons.Default.MenuBook
        50 -> Icons.Default.CardGiftcard
        100 -> Icons.Default.EmojiEvents
        else -> Icons.Default.SportsEsports
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        when (item.points) {
                            30 -> Color(0xFFFFF6D5)
                            50 -> Color(0xFFE7F6FF)
                            100 -> Color(0xFFFFEAF1)
                            else -> Color(0xFFEFF8E9)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(item.emoji, fontSize = 28.sp)
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(item.name, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(item.category, color = Color(0xFF666666), fontSize = 13.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFFF4F4F4))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text("${item.points}积分", fontSize = 12.sp, color = Color(0xFF555555))
                    }
                    if (redeemed) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2EAF57), modifier = Modifier.size(16.dp))
                            Text("已兑换", color = Color(0xFF2EAF57), fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
                        }
                    }
                }
            }

            Button(onClick = onRedeem, shape = RoundedCornerShape(16.dp)) {
                Text(if (redeemed) "取消" else "立即兑换")
            }
        }
    }
}
