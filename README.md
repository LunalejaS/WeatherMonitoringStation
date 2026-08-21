

Readme · MD
# Weather Monitoring Station
 
> Introduction to Observer Pattern
 
## Description
 
The context of this project is about a small simulation of an internet-based weather monitoring station. The system is built around a `WeatherData` object that tracks current weather conditions (temperature, humidity, and barometric pressure) and provides them to different display elements.
 
The main goal is to allow multiple displays to receive real-time updates whenever the weather measurements change, without the `WeatherData` object needing to know anything about the specific displays that consume its data. New displays can be plugged in at any time without modifying `WeatherData` or any of the existing displays.
 
- **Note:** The subscription behavior is represented through the `Subject` and `Observer` interfaces, and new displays can be added at any time without modifying `WeatherData`.
 
## UML Diagram
![alt text](<weathermonitoringstation Class diagram.png>)
 
## Project Structure
 
- Package: `Subjects`
1. *interface* `Subject`
2. class `WeatherData`
- Package: `Observers`
1. *interface* `Observer`
2. *interface* `DisplayElement`
3. class `CurrentConditions`
4. class `WeatherStatistics`
5. class `SimpleForecast`
6. class `HeatIndex`
7. class `OnlyPressure`
- `Main`
 
# How to Run
 
1. Clone or download the repository.
2. Open the project in a Java-compatible IDE such as VS Code, IntelliJ IDEA, or Eclipse.
3. Make sure Java is correctly installed and configured.
4. Run the `Main` class.
5. Check the console output to observe how every display is updated in real time as new measurements come in.
6. Learnings
 
## Observer Pattern
 
The Observer Pattern allows `WeatherData` to notify a group of independent displays whenever its measurements change, without knowing anything about how each display works internally. In this project, each display implements the `Observer` interface to receive updates and the `DisplayElement` interface to render its own output.
 
This allows new displays to subscribe to `WeatherData` without modifying the `WeatherData` class itself.
 
### Notification Flow
 
One of the main requirements of the exercise is that every subscribed display gets notified as soon as the weather conditions change.
 
By default, `WeatherData` keeps a list of registered observers:
 
`CurrentConditions` shows the latest temperature, humidity, and pressure.
`WeatherStatistics` tracks the min, max, and average temperature.
`SimpleForecast` predicts the weather based on pressure trends.
`HeatIndex` calculates the perceived temperature from temperature and humidity.
`OnlyPressure` shows only the current atmospheric pressure.
 
Whenever `setMeasurements()` is called, `WeatherData` calls `notifyObservers()`, which triggers `update()` on every registered display, so all of them refresh automatically.
 
*Last Modification: 20/08/2026*
> Luna A. Sandoval Rodríguez
 
