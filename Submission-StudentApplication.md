# Programming Portfolio - Student Application


*Please complete this document to confirm the work that has been done. You will also add your reflective report in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.

Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.

PLEASE COMMIT TO THE MAIN BRANCH

---

### Student Application ###
(Please note that all these screens are not required - please add/remove as applicable)

|   **Application Screen 1 ${\color{blue}-- completed}$**   |   **Application Screen 2 ${\color{blue}-- completed}$**    | **Application Screen 3 ${\color{blue}-- completed}$**   |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 1](./images/TopicScreen.png) | ![application part 2](./images/QuestionScreen.png) |  ![application part 3](./images/SummaryScreen.png) |


|   **Application Screen 4 ${\color{blue}-- completed}$** |   **Application Screen 5 ${\color{green}-- todo}$**   |   **Application Screen 6 ${\color{green}-- todo}$**    |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 4](./images/SummaryScreenWithResults.png) | ![application part 5](./images/placeholder.jpg) | ![application part 6](./images/placeholder.jpg) |


---

# REFLECTIVE REPORT

(As a guide, Indicative Content - lifecycle, activity, declarative UI (Compose), LazyLists, Serialization, ROOM, Recomposition, Orientation Changes, ViewModel, Design Patterns - please add to this list as appropriate 🙂 )

Please format with appropriate markdown syntax - the choice of how to present it is up to you, suggestions are; long report, by feature, as a diary, by reference to commit points.

Code snippets and screenshots are encouraged to support your explanation

Remember to include how AI has supported your development and understanding if applicable

Please limit the wordcount to a maximum of 3000 words

Include a bibliography if appropriate - this is excluded from a word count

### Lifecycle

I learned that mobile apps follow a lifecycle consisting of states such as onCreate(), onStart(), onResume(), onPause(), onStop(), and onDestroy(). These states reflect the nature of how moblie apps are used by the user. In a better sense, it makes it more user friendly being able to have several apps on hold in the background and choosing which one you need or do not need in the moment. I think it was said that modern phones are like mini computers and I think that the lifecycle makes the management of memory on these modern phones operate more smoothly.

### Activity

It is said that an acitivity provides a container or a window for the app to draw its User Interface (UI). I see activities as an available action that you can take and other actions can also be done outside of the current action like how you can take a phone call when you are using a calculator. This made me think that maybe the lock screen and home screen of a moblie phone is also an activity where you can choose which application to open.

### Declarative UI (Compose)

Jetpack Compose is the UI toolkit for android and what stands out to me the most is that they are like functions were you just pass in arguments. I am not very familiar with how other languages handles the creation of UI but the declarative aspect of Jatpack Compose makes it simple and easy to apply. To me the separation of the resources like strings, drawables(images), and fonts, made it easier to apply it across different UI screens.

### LazyLists

Lazy column is one of the Composable functions that is used to display the results of the quiz. Unlike a regular column, a lazy column is more useful in situations where there is a long list of information. Instead of using memory to load all the information at once on the UI, lazy column uses memory to only display what is visible on screen.

### Nav Host

Nav Host refers to the concept of navigating to different UI screen in an application. Like the student application, it consist of different screens, TopicScreen, QuestionScreen, SummaryScreen. It is a important concept because it makes it easier to change the UI and see where data is passed across the app whether data is being inputted or outputted.

### ViewModel

From my understanding, the ViewModel handles the logic of the application when inputed data needs computation or updating the UI. At first, when creating the student application, most of the logic happened in the different routes/navigation. ChatGPT explained that while this works, the larger the code becomes, the harder it is to handle. After applying the concept of ViewModel, my code did indeed become more simple to manage and easier to reference the data that is going to be used by the UI. Most data goes in the UiState, UiState is a data class and consist of empty variables to store data changes to display in the UI later like the SummaryScreen to display the score.

### Serialization

In Kotlin there is a @Serialization annotation where it can understand formated data such as JSON. So far I have only used it to decode it make it into a <QuestionsList> so that its data can be passed across different UI screens.
