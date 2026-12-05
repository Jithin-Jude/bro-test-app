package com.jithin.brotestapp.features.wellness_dimensions.compose.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jithin.brotestapp.features.wellness_dimensions.EightDWellnessViewModel
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WellnessDetailsScreenView(
    id: String,
    modifier: Modifier = Modifier,
    viewModel: EightDWellnessViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    val dimension = viewModel.getDimension(id)

    if (dimension != null) {
        var selectedTab by remember { mutableIntStateOf(0) }
        val tabs = listOf("Overview", "Practices", "Learn", "Track")

        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "${dimension.title} Wellness",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Header Card
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = dimension.icon,
                                    contentDescription = dimension.title,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }

                        Text(
                            text = dimension.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = dimension.shortDescription,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Tabs Row
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
                ) {
                    PrimaryTabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        text = title,
                                        fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            )
                        }
                    }
                }

                // Tab Content based on selectedTab
                when (selectedTab) {
                    0 -> OverviewTabContent(dimension)
                    1 -> PracticesTabContent(dimension)
                    2 -> LearnTabContent(dimension)
                    3 -> TrackTabContent(dimension)
                }
            }
        }
    }
}

@Composable
private fun OverviewTabContent(dimension: WellnessDimension) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "About ${dimension.title} Wellness",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = dimension.longDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.4f
                )
            }
        }

        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Why it matters",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = getWhyItMattersText(dimension.id),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.4f
                )
            }
        }
    }
}

@Composable
private fun PracticesTabContent(dimension: WellnessDimension) {
    val practices = getPracticesForDimension(dimension.id)
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Recommended Practices",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        practices.forEach { practice ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = practice.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = "Duration",
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = practice.duration,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Text(
                        text = practice.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun LearnTabContent(dimension: WellnessDimension) {
    val learnItems = getLearnItemsForDimension(dimension.id)
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Articles & Insights",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        learnItems.forEach { item ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = item.readTime,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Text(
                        text = item.content,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.4f
                    )
                }
            }
        }
    }
}

@Composable
private fun TrackTabContent(dimension: WellnessDimension) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Tracking & Progress",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Tracking",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Text(
                    text = "Log Your ${dimension.title} Wellness",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Consistent daily check-ins help you build lasting awareness and positive habits in this dimension.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Button(
                    onClick = { /* Action to log today's check-in */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Check In Today")
                }
            }
        }
    }
}

data class PracticeItem(val title: String, val description: String, val duration: String)
data class LearnItem(val title: String, val readTime: String, val content: String)

private fun getPracticesForDimension(id: String): List<PracticeItem> {
    return when (id.lowercase()) {
        "emotional" -> listOf(
            PracticeItem("5-Minute Mindfulness Pause", "Take a brief pause to observe thoughts and feelings without judgment.", "5 mins"),
            PracticeItem("Emotion Labeling", "Write down exact emotions you are feeling right now to build self-awareness.", "3 mins"),
            PracticeItem("Gratitude Reflection", "Note 3 things or moments that brought you comfort or joy today.", "5 mins")
        )
        "occupational" -> listOf(
            PracticeItem("Boundary Setting", "Define clear start and end times for work tasks to protect personal time.", "5 mins"),
            PracticeItem("Skill Micro-Learning", "Dedicate a few minutes to learn a new tool or concept related to your career.", "10 mins"),
            PracticeItem("Workplace Gratitude", "Send a note of appreciation to a colleague or mentor.", "3 mins")
        )
        "intellectual" -> listOf(
            PracticeItem("Curiosity Reading", "Read an article or chapter on a topic outside your usual field.", "15 mins"),
            PracticeItem("Brainstorming Session", "Write down 5 creative solutions or ideas for a current challenge.", "10 mins"),
            PracticeItem("Puzzle or Logic Game", "Engage in a quick mental exercise like chess, sudoku, or word puzzles.", "10 mins")
        )
        "environmental" -> listOf(
            PracticeItem("Workspace Reset", "Declutter and organize your immediate physical workspace.", "10 mins"),
            PracticeItem("Nature Connection", "Spend a few moments outdoors observing plants, trees, or sky.", "10 mins"),
            PracticeItem("Sustainable Swap", "Identify one eco-friendly habit to adopt this week, like reducing single-use plastics.", "5 mins")
        )
        "financial" -> listOf(
            PracticeItem("Expense Review", "Review today's transactions and ensure alignment with budget goals.", "5 mins"),
            PracticeItem("Savings Transfer", "Automatically transfer a small amount to your savings or investment account.", "3 mins"),
            PracticeItem("Financial Goal Check", "Visualize your top financial milestone and review progress.", "5 mins")
        )
        "social" -> listOf(
            PracticeItem("Meaningful Check-in", "Reach out to a friend or family member with a thoughtful message.", "5 mins"),
            PracticeItem("Active Listening Practice", "Have a conversation focused entirely on understanding another person's perspective.", "15 mins"),
            PracticeItem("Community Contribution", "Explore local volunteer or group activities.", "10 mins")
        )
        "physical" -> listOf(
            PracticeItem("Morning Mobility Flow", "Gentle stretching to awaken muscles and improve joint flexibility.", "10 mins"),
            PracticeItem("Hydration Boost", "Drink a full glass of water and take deep breaths.", "2 mins"),
            PracticeItem("Brisk Walk", "Take a refreshing walk outdoors to boost energy and circulation.", "15 mins")
        )
        "spiritual" -> listOf(
            PracticeItem("Inner Stillness", "Sit in quiet meditation or contemplation, focusing on your breath.", "10 mins"),
            PracticeItem("Values Alignment", "Reflect on whether your recent actions align with your core personal values.", "5 mins"),
            PracticeItem("Nature Appreciation", "Observe the beauty of the natural world with wonder and gratitude.", "10 mins")
        )
        else -> listOf(
            PracticeItem("Mindful Breathing", "Take slow, deep breaths to center your mind and body.", "5 mins"),
            PracticeItem("Daily Reflection", "Journal about your experiences and key takeaways today.", "5 mins")
        )
    }
}

private fun getLearnItemsForDimension(id: String): List<LearnItem> {
    return when (id.lowercase()) {
        "emotional" -> listOf(
            LearnItem("Understanding Emotional Triggers", "4 min read", "Learn how external events influence internal reactions and how creating a mindful pause empowers you to respond thoughtfully rather than reacting automatically."),
            LearnItem("The Power of Vulnerability", "5 min read", "Explore how accepting and expressing emotions appropriately fosters deeper self-compassion and healthier interpersonal relationships.")
        )
        "occupational" -> listOf(
            LearnItem("Finding Work-Life Harmony", "5 min read", "Strategies for balancing professional ambition with personal wellbeing, avoiding burnout, and deriving true enrichment from your work."),
            LearnItem("Effective Workplace Communication", "4 min read", "How to build supportive relationships with colleagues and advocate for your professional growth constructively.")
        )
        "intellectual" -> listOf(
            LearnItem("Cultivating Lifelong Curiosity", "4 min read", "Why staying intellectually curious enhances cognitive vitality, adaptability, and creative problem-solving skills."),
            LearnItem("The Art of Critical Thinking", "6 min read", "Methods for evaluating information objectively, exploring new ideas, and challenging your mind effectively.")
        )
        "environmental" -> listOf(
            LearnItem("How Spaces Shape Wellbeing", "4 min read", "Discover the profound impact of organized, stimulating, and pleasant physical environments on your mental clarity and mood."),
            LearnItem("Sustainable Living Basics", "5 min read", "Small, impactful steps toward environmental stewardship, conservation, and global ecological health.")
        )
        "financial" -> listOf(
            LearnItem("Mastering Mindful Spending", "5 min read", "Aligning your financial decisions with your core values to reduce money anxiety and build long-term security."),
            LearnItem("The Basics of Smart Budgeting", "6 min read", "Practical frameworks for living within your means, saving consistently, and planning for future milestones.")
        )
        "social" -> listOf(
            LearnItem("Building a Strong Support System", "5 min read", "The importance of authentic connection, belonging, and nurturing reciprocal relationships in your community."),
            LearnItem("Navigating Conflict with Empathy", "4 min read", "Techniques for effective communication and resolving interpersonal differences constructively.")
        )
        "physical" -> listOf(
            LearnItem("The Science of Rest and Sleep", "5 min read", "Why restorative sleep and adequate recovery are vital cornerstones of physical health, immunity, and energy."),
            LearnItem("Fueling Your Body for Vitality", "6 min read", "Understanding balanced nutrition, mindful eating habits, and the role of regular physical activity.")
        )
        "spiritual" -> listOf(
            LearnItem("Discovering Personal Meaning", "5 min read", "Exploring core beliefs, values, and practices that connect you to a greater sense of purpose and inner peace."),
            LearnItem("Mindfulness and Inner Harmony", "4 min read", "How quiet reflection and alignment with your principles enrich your spiritual well-being.")
        )
        else -> listOf(
            LearnItem("Foundations of Wellness", "4 min read", "An introduction to holistic wellbeing and integrating positive habits into your daily routine."),
            LearnItem("Sustaining Long-Term Habits", "5 min read", "Proven strategies for turning positive intentions into lasting lifestyle changes.")
        )
    }
}

private fun getWhyItMattersText(id: String): String {
    return when (id.lowercase()) {
        "emotional" -> "Recognizing emotions can help you respond thoughtfully instead of reacting automatically."
        "occupational" -> "Finding purpose in your work prevents burnout and brings lasting personal fulfillment."
        "intellectual" -> "Continuous learning keeps your mind sharp, adaptable, and open to new creative possibilities."
        "environmental" -> "A clean, peaceful surrounding directly reduces stress and enhances your daily focus and mood."
        "financial" -> "Financial clarity reduces chronic anxiety and gives you the freedom to pursue your goals with confidence."
        "social" -> "Deep social connections provide vital emotional support and a profound sense of belonging."
        "physical" -> "Taking care of your body builds the energy, resilience, and vitality needed to enjoy life fully."
        "spiritual" -> "A strong sense of purpose and inner peace anchors you through life's inevitable uncertainties."
        else -> "Nurturing this dimension creates balance, resilience, and an overall higher quality of life."
    }
}

