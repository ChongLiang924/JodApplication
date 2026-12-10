package com.example.myapplication.worker

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Job
import com.example.myapplication.JobApplication
import com.example.myapplication.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobSearchScreen(viewModel: MainViewModel, navController: NavController) {
    //collectAsState when the data in viewModel change the jobs variable data also change and the UI also change
    val jobs by viewModel.jobs.collectAsState()
    val savedJobIds by viewModel.savedJobIds.collectAsState()
    val applications by viewModel.applications.collectAsState()

    //use to store the thing that user type in the search bar
    var searchQuery by remember { mutableStateOf("") }
    //use to store the filter for the salary range
    var selectedSalaryRange by remember { mutableStateOf("All") }
    //store for the job type
    var selectedTypeFilter by remember { mutableStateOf("All") }
    //use to control the filter show or no
    var showFilters by remember { mutableStateOf(false) }
    //the four tab at the bottom of the screen default is 0 which is the search part
    var currentBottomTab by remember { mutableIntStateOf(0) }

    val primaryPurple = Color(0xFF7E57C2)
    val darkPurple = Color(0xFF512DA8)
    val softSurface = Color(0xFFF5F3FF)
    val textDark = Color(0xFF1E1B4B)

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(primaryPurple, darkPurple)
    )

    Box(modifier = Modifier.fillMaxSize().background(backgroundBrush)) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Surface(
                    color = softSurface.copy(alpha = 0.95f),
                    shadowElevation = 8.dp,
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                ) {
                    Column(modifier = Modifier.statusBarsPadding().padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {//show the first text in the search page
                                Text("Discovery 🌟", fontSize = 24.sp, fontWeight = FontWeight.Black, color = primaryPurple)
                                Text("Find your dream job", fontSize = 12.sp, color = primaryPurple.copy(alpha = 0.6f))
                            }
                            Surface( //show the user profile with a surface and nagivate to worker profile when click it
                                onClick = { navController.navigate("worker_profile") },
                                shape = CircleShape,
                                color = primaryPurple,
                                shadowElevation = 4.dp
                            ) {
                                Box(modifier = Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        //use to search
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search...", color = primaryPurple.copy(alpha = 0.4f)) },
                            //the search icon
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = primaryPurple) },
                            trailingIcon = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (searchQuery.isNotEmpty()) {
                                        //if it is not empty in the search bar then a x icon appear
                                        // use to delete all of the word in search bar
                                        IconButton(onClick = { searchQuery = "" }) {
                                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = primaryPurple)
                                        }
                                    }
                                    //the filter button click to show the filter and not show
                                    IconButton(onClick = { showFilters = !showFilters }) {
                                        Icon(
                                            Icons.Default.Tune,
                                            contentDescription = "Filter",
                                            tint = if (showFilters || selectedSalaryRange != "All" || selectedTypeFilter != "All") primaryPurple else Color.Gray
                                        )
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            singleLine = true,
                            textStyle = TextStyle(color = textDark, fontSize = 16.sp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = primaryPurple,
                                unfocusedBorderColor = Color(0xFFDED9FF),
                                focusedContainerColor = Color.White.copy(alpha = 0.5f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.5f),
                                focusedTextColor = textDark,
                                unfocusedTextColor = textDark
                            )
                        )

                        //the filter part
                        AnimatedVisibility(visible = showFilters) {
                            Column {
                                Spacer(modifier = Modifier.height(12.dp))
                                Text("Salary Range", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = primaryPurple)
                                Spacer(modifier = Modifier.height(4.dp))
                                // a lazy row use to left to right the lazy column is up to bottom
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("All", "< 3k", "3k - 10k", "> 10k").forEach { range ->
                                        item {
                                            FilterChip(
                                                //light the current click
                                                selected = selectedSalaryRange == range,
                                                //the action
                                                onClick = { selectedSalaryRange = range },
                                                label = { Text(range) }
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                //job type
                                Text("Job Type", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = primaryPurple)
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("All", "Full-time", "Part-time").forEach { type ->
                                        FilterChip(
                                            selected = selectedTypeFilter == type,
                                            onClick = { selectedTypeFilter = type },
                                            label = { Text(type) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            //the bottom part which is control the screen
            //0 for jobs (search)
            //1 for save
            //2 for my job (check all of the application)
            //3 for history (use for the application are completed)
            bottomBar = {
                NavigationBar(
                    containerColor = softSurface,
                    tonalElevation = 8.dp,
                    modifier = Modifier.clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                ) {
                    //make the 4 tab with the index , name and icon and make them become a row and display at the bottom
                    listOf(
                        Triple(0, "Jobs", Icons.Default.Work),
                        Triple(1, "Saved", Icons.Default.Bookmark),
                        Triple(2, "My Job", Icons.AutoMirrored.Filled.Assignment),
                        Triple(3, "History", Icons.Default.History)
                    ).forEach { (idx, label, icon) ->
                        NavigationBarItem(
                            //light the current chosen tab
                            selected = currentBottomTab == idx,
                            //the action while click the tab
                            onClick = { currentBottomTab = idx },
                            icon = { Icon(icon, contentDescription = null) },
                            label = { Text(label, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = primaryPurple,
                                indicatorColor = Color(0xFFDED9FF)
                            )
                        )
                    }
                }
            }
        ) { padding ->
            //based on the tab display the output
            Box(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp)) {
                when (currentBottomTab) {
                    //pass in the query and filter and all of the information and set the resetFilter action
                    0 -> JobTab(
                        jobs = jobs,
                        applications = applications,
                        savedIds = savedJobIds,
                        query = searchQuery,
                        salaryRange = selectedSalaryRange,
                        selectedType = selectedTypeFilter,
                        viewModel = viewModel,
                        onResetFilters = {
                            searchQuery = ""
                            selectedSalaryRange = "All"
                            selectedTypeFilter = "All"
                        }
                    ) { navController.navigate("job_details/$it/-1") }
                    1 -> SavedTab(jobs, applications, savedJobIds, viewModel) { navController.navigate("job_details/$it/-1") }
                    2 -> AppsTab(applications, jobs, viewModel, showCompletedOnly = false) { navController.navigate("job_details/$it/-1") }
                    3 -> AppsTab(applications, jobs, viewModel, showCompletedOnly = true) { navController.navigate("job_details/$it/-1") }
                }
            }
        }
    }
}

private fun extractNumericSalary(raw: String): Int {
    //replace the RM35.00 become RM35
    val clean = raw.replace(",", "").replace(".00", "")
    //only catch the number ignore the RM
    val match = Regex("""\d+""").find(clean)
    //if can not catch then return 0
    return match?.value?.toIntOrNull() ?: 0
}

@Composable
//the UI for search and filter in the job search screen
fun JobTab(
    jobs: List<Job>,
    applications: List<JobApplication>,
    savedIds: Set<Int>,
    query: String,
    salaryRange: String,
    selectedType: String,
    viewModel: MainViewModel,
    onResetFilters: () -> Unit,
    onOpenJob: (Int) -> Unit
) {
    //store all of the completed or approved application
    val filledJobIds = applications.filter { it.status == "Approved" || it.status == "Completed" }.map { it.jobId }.toSet()
    val filtered = jobs.filter { job ->
        //filter the job already approved or completed
        val notFilled = job.id !in filledJobIds
        //search the job based on the keyword
        val matchSearch = job.title.contains(query, ignoreCase = true) || job.company.contains(query, ignoreCase = true)
        //use regex change the salary and set the range
        val salaryNum = extractNumericSalary(job.salary)
        val matchSalary = when (salaryRange) {
            "< 3k" -> salaryNum in 1..3000
            "3k - 10k" -> salaryNum in 3001..10000
            "> 10k" -> salaryNum > 10000
            else -> true
        }
        //use to check the job type is part time or full time
        val matchType = if (selectedType == "All") true else job.type.equals(selectedType, ignoreCase = true)
        //when the job is fullfil all of the requirement then show the job
        notFilled && matchSearch && matchSalary && matchType
    }

    if (filtered.isEmpty()) {
        //if can not find the match job show this message and reset the filter button
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("No jobs found 🧸", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = onResetFilters,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.8f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Reset Filters 🔄", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else { //if can find the job they show it using lazy column
        LazyColumn(contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(filtered) { job -> JobCard(job, savedIds.contains(job.id), false, viewModel, onOpenJob) }
        }
    }
}

@Composable
//use to create card with the template
//use to display the search or filter output
fun JobCard(job: Job, isSaved: Boolean, isClosed: Boolean = false, viewModel: MainViewModel, onOpenJob: (Int) -> Unit) {
    //create a card
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    //show the job title , company name , and save button
                    Text(job.title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1B4B))
                    Text(job.company, fontSize = 14.sp, color = Color(0xFF7E57C2))
                }
                IconButton(onClick = { viewModel.toggleSaveJob(job.id) }) {
                    Icon(if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = null, tint = if (isSaved) Color.Red else Color(0xFF7E57C2))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                //use green pill show the salary
                Surface(color = Color(0xFFDCFCE7), shape = RoundedCornerShape(8.dp)) {
                    Text(job.salary, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = Color(0xFF16A34A), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(8.dp))
                //use blue pill show the job type
                Surface(color = Color(0xFFE0E7FF), shape = RoundedCornerShape(8.dp)) {
                    Text(job.type, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = Color(0xFF4338CA), fontSize = 12.sp)
                }
                //if the job saved and already approved other person show closed
                if (isClosed) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(color = Color(0xFFFEE2E2), shape = RoundedCornerShape(8.dp)) {
                        Text("Closed 🔒", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = Color(0xFFEF4444), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                //the view button so click it can show the more detail information about the job
                onClick = { onOpenJob(job.id) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (isClosed) Color(0xFF9CA3AF) else Color(0xFF7E57C2))
            ) {
                Text(if (isClosed) "Position Closed 🔒" else "View Details ✨", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
//use for the my job part to show all of the application that make by the current user
fun SavedTab(jobs: List<Job>, applications: List<JobApplication>, savedIds: Set<Int>, viewModel: MainViewModel, onOpenJob: (Int) -> Unit) {
    val filledJobIds = applications.filter { it.status == "Approved" || it.status == "Completed" }.map { it.jobId }.toSet()
    val saved = jobs.filter { savedIds.contains(it.id) }
    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text("Saved for Later 💖", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))
        if (saved.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Your list is empty 🧺", color = Color.White.copy(alpha = 0.7f)) }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(saved) { job ->
                    val isClosed = job.id in filledJobIds
                    JobCard(job, true, isClosed, viewModel, onOpenJob)
                }
            }
        }
    }
}

@Composable
fun AppsTab(
    apps: List<JobApplication>,
    jobs: List<Job>,
    viewModel: MainViewModel,
    showCompletedOnly: Boolean = false,
    onOpenJob: (Int) -> Unit
) {
    //store all of the application i make
    val myAppsAll = apps.filter { it.workerEmail == viewModel.currentUser?.email }
    //if go to history only show the application is completed
    val myApps = if (showCompletedOnly) myAppsAll.filter { it.status == "Completed" } else myAppsAll
    //store the application want to cancel
    var applicationToCancel by remember { mutableStateOf<JobApplication?>(null) }

    Column(modifier = Modifier.padding(top = 16.dp)) {
        //check is go history or not
        Text(if (showCompletedOnly) "Completed History 📜" else "My Applications 🌈", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))
        //if there is no application
        if (myApps.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(if (showCompletedOnly) "No completed jobs yet 🎈" else "No applications yet 🎈", color = Color.White.copy(alpha = 0.7f))
            }
        } else {
            //use lazy column to display all of the application
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(myApps) { app ->
                    val job = jobs.find { it.id == app.jobId }
                    //use card to show the detail for the application information
                    Card(modifier = Modifier.fillMaxWidth().clickable { onOpenJob(app.jobId) }, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF))) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(job?.title ?: "Job", fontWeight = FontWeight.Bold, color = Color(0xFF1E1B4B))
                                Text(job?.company ?: "Company", fontSize = 12.sp, color = Color(0xFF7E57C2))
                                if (app.message.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = "Note: “${app.message}”", fontSize = 11.sp, fontStyle = FontStyle.Italic, color = Color(0xFF6B7280), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                            //display the status
                            Column(horizontalAlignment = Alignment.End) {
                                Surface(color = when(app.status) { "Approved", "Completed" -> Color(0xFFDCFCE7); "Rejected" -> Color(0xFFFEE2E2); else -> Color(0xFFFEF9C3) }, shape = CircleShape) {
                                    Text(app.status, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = when(app.status) { "Approved", "Completed" -> Color(0xFF16A34A); "Rejected" -> Color.Red; else -> Color(0xFF854D0E) })
                                }
                                //if the status is pending show one more surface anf clickable to cancel
                                if (app.status == "Pending") {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = "Withdraw", color = Color(0xFFEF4444), fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { applicationToCancel = app }.padding(4.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    applicationToCancel?.let { targetApp ->
        AlertDialog(
            onDismissRequest = { applicationToCancel = null },
            shape = RoundedCornerShape(20.dp),
            containerColor = Color.White,
            title = { Text("Withdraw Application? ⚠️", fontWeight = FontWeight.Bold, color = Color(0xFF1E1B4B)) },
            text = { Text("Are you sure you want to cancel your job application?", color = Color(0xFF4B5563)) },
            confirmButton = {
                Button(onClick = { viewModel.cancelApplication(targetApp.id); applicationToCancel = null }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))) { Text("Confirm Withdraw", color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { applicationToCancel = null }) { Text("Keep Application", color = Color.Gray) } }
        )
    }
}