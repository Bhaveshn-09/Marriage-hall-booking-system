# Marriage Hall Booking Management System

Spring Boot REST API mini project based on Project No. 7 in the supplied college specification.

## Requirements
- JDK 17 or newer
- Spring Tools Suite (STS) / Spring Tool Suite for Eclipse
- Maven (STS can use the included Maven project configuration)
- Postman (for API testing)

## Import into STS
1. Extract `marriage-hall-booking.zip`.
2. Open STS and choose **File > Import**.
3. Select **Maven > Existing Maven Projects** and click **Next**.
4. Browse to the extracted `marriage-hall-booking` folder.
5. Ensure `pom.xml` is selected, then click **Finish**.
6. Wait for Maven dependencies to download.

## Database (H2)
This version uses the H2 in-memory database. You do not need to install or configure MySQL.
The database and `MarriageHallBookings` table are created automatically when the application starts.
Data is temporary and is cleared when the application stops.

Run the application as **Run As > Spring Boot App**.

### View the database
1. Start the Spring Boot application.
2. Open `http://localhost:8080/h2-console` in your browser.
3. Use these connection settings:
   - JDBC URL: `jdbc:h2:mem:marriage_hall_db`
   - User Name: `sa`
   - Password: leave blank
4. Click **Connect**.
5. Run `SELECT * FROM MARRIAGE_HALL_BOOKINGS;` to view saved bookings.

## API base URL
`http://localhost:8080/api/v1/hallbookings`

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/v1/hallbookings` | Add a booking |
| GET | `/api/v1/hallbookings` | List all bookings |
| GET | `/api/v1/hallbookings/{id}` | Get booking by ID |
| PUT | `/api/v1/hallbookings/{id}` | Update a booking |
| DELETE | `/api/v1/hallbookings/{id}` | Cancel a booking (sets status to CANCELLED) |
| GET | `/api/v1/hallbookings/reports/dates?start=2027-01-01&end=2027-01-31` | Search event date range |
| GET | `/api/v1/hallbookings/reports/capacity?minCapacity=100` | Search minimum capacity |
| GET | `/api/v1/hallbookings/reports/status?status=CONFIRMED` | Search by status |

## Sample POST body
Use a future date when testing. Example:

```json
{
  "customerName": "Aarav Sharma",
  "hallName": "Royal Palace Hall",
  "eventDate": "2027-12-20",
  "hallCapacity": 500,
  "rentAmount": 75000.00,
  "bookingStatus": "CONFIRMED"
}
```

## Business rules implemented
- Event date must be in the future.
- Hall capacity must be greater than 50.
- Rent amount must be greater than zero.
- The same hall cannot have two non-cancelled bookings on the same date.
- Deleting/cancelling a booking changes its status to `CANCELLED`, preserving the record.

## Notes
- This is a REST API backend; it does not include a web-page frontend. This H2 version uses temporary in-memory storage; data resets when the app stops.
- For a classroom/demo project, the duplicate check is implemented in the service layer. For production use, add a database-level concurrency-safe reservation constraint/locking strategy.

  HOME PAGE
<img width="1903" height="879" alt="Screenshot 2026-12-12 092255" src="https://github.com/user-attachments/assets/507d6cd7-6369-4905-a230-24f4cd4d2af5" />

 BOOKING FINDING
<img width="1902" height="730" alt="Screenshot 2026-12-12 092320" src="https://github.com/user-attachments/assets/d95a4ac2-d6e6-45dc-8c72-f3fb13ca0f84" />

BOOK A MARRIAGE HALL
<img width="1214" height="509" alt="Screenshot 2026-12-12 092350" src="https://github.com/user-attachments/assets/0c182f37-1b42-4e05-879b-a54f9df5af8a" />

https://marriagehallbookingmanagement-production-21269b1b.up.railway.app/

