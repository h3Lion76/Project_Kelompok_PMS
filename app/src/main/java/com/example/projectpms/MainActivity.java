package com.example.projectpms;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Screens
    private ScrollView homeScreen, loginScreen, registerScreen, dashboardScreen,
            detailScreen, filterScreen, propertyDetailScreen,
            roomSelectionScreen, bookingHistoryScreen, reviewScreen;

    // User data
    private String currentUser = null;
    private List<User> users = new ArrayList<>();
    private List<Hotel> hotels = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private List<Review> reviews = new ArrayList<>();

    // Current selections
    private Hotel selectedHotel = null;
    private Room selectedRoom = null;

    // Filter criteria
    private int minPrice = 0, maxPrice = 10000000;
    private int minRating = 0;
    private String selectedFacility = "Semua";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize data
        initializeData();

        // Create UI
        createUI();

        // Show home screen
        showScreen(homeScreen);
    }

    private void initializeData() {
        // Sample hotels
        hotels.add(new Hotel("Grand Luxury Hotel", "Jakarta", 1500000, 4.8f,
                new String[]{"WiFi", "Kolam Renang", "Gym", "Restaurant"},
                "Hotel bintang 5 dengan pemandangan kota yang menakjubkan",
                new Room[]{
                        new Room("Deluxe Room", 1500000, "King Bed, 35m²"),
                        new Room("Executive Suite", 2500000, "King Bed, 60m²"),
                        new Room("Presidential Suite", 5000000, "King Bed, 120m²")
                }));

        hotels.add(new Hotel("Comfort Inn", "Bandung", 500000, 4.2f,
                new String[]{"WiFi", "Parking", "Restaurant"},
                "Hotel nyaman di pusat kota Bandung",
                new Room[]{
                        new Room("Standard Room", 500000, "Queen Bed, 25m²"),
                        new Room("Superior Room", 750000, "King Bed, 30m²")
                }));

        hotels.add(new Hotel("Beach Resort Paradise", "Bali", 2000000, 4.9f,
                new String[]{"WiFi", "Kolam Renang", "Gym", "Restaurant", "Spa", "Beach Access"},
                "Resort tepi pantai dengan fasilitas lengkap",
                new Room[]{
                        new Room("Ocean View Room", 2000000, "King Bed, 40m²"),
                        new Room("Beach Villa", 3500000, "King Bed + Living, 80m²"),
                        new Room("Pool Villa", 5500000, "King Bed + Private Pool, 100m²")
                }));

        hotels.add(new Hotel("Budget Stay", "Surabaya", 300000, 3.9f,
                new String[]{"WiFi", "Parking"},
                "Hotel budget dengan fasilitas memadai",
                new Room[]{
                        new Room("Economy Room", 300000, "Double Bed, 20m²"),
                        new Room("Standard Room", 450000, "Queen Bed, 25m²")
                }));
    }

    private void createUI() {
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(20, 20, 20, 20);

        // Create all screens
        homeScreen = createHomeScreen();
        loginScreen = createLoginScreen();
        registerScreen = createRegisterScreen();
        dashboardScreen = createDashboardScreen();
        filterScreen = createFilterScreen();
        propertyDetailScreen = createPropertyDetailScreen();
        roomSelectionScreen = createRoomSelectionScreen();
        bookingHistoryScreen = createBookingHistoryScreen();
        reviewScreen = createReviewScreen();

        mainLayout.addView(homeScreen);
        mainLayout.addView(loginScreen);
        mainLayout.addView(registerScreen);
        mainLayout.addView(dashboardScreen);
        mainLayout.addView(filterScreen);
        mainLayout.addView(propertyDetailScreen);
        mainLayout.addView(roomSelectionScreen);
        mainLayout.addView(bookingHistoryScreen);
        mainLayout.addView(reviewScreen);

        setContentView(mainLayout);
    }

    private ScrollView createHomeScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("🏨 Hotel Reservation System");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 30);
        layout.addView(title);

        TextView welcome = new TextView(this);
        welcome.setText("Selamat datang di sistem reservasi hotel terbaik!\n\nTemukan hotel impian Anda dengan mudah dan cepat.");
        welcome.setTextSize(16);
        welcome.setPadding(0, 0, 0, 30);
        layout.addView(welcome);

        Button loginBtn = new Button(this);
        loginBtn.setText("Masuk");
        loginBtn.setOnClickListener(v -> showScreen(loginScreen));
        layout.addView(loginBtn);

        Button registerBtn = new Button(this);
        registerBtn.setText("Daftar");
        registerBtn.setOnClickListener(v -> showScreen(registerScreen));
        layout.addView(registerBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createLoginScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Masuk");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 30);
        layout.addView(title);

        EditText emailInput = new EditText(this);
        emailInput.setHint("Email");
        layout.addView(emailInput);

        EditText passwordInput = new EditText(this);
        passwordInput.setHint("Password");
        passwordInput.setInputType(129); // Password type
        layout.addView(passwordInput);

        Button loginBtn = new Button(this);
        loginBtn.setText("Masuk");
        loginBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString();
            String password = passwordInput.getText().toString();

            if (login(email, password)) {
                Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show();
                showScreen(dashboardScreen);
                refreshDashboard();
            } else {
                Toast.makeText(this, "Email atau password salah!", Toast.LENGTH_SHORT).show();
            }
        });
        layout.addView(loginBtn);

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(homeScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createRegisterScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Daftar Akun Baru");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 30);
        layout.addView(title);

        EditText nameInput = new EditText(this);
        nameInput.setHint("Nama Lengkap");
        layout.addView(nameInput);

        EditText emailInput = new EditText(this);
        emailInput.setHint("Email");
        layout.addView(emailInput);

        EditText passwordInput = new EditText(this);
        passwordInput.setHint("Password");
        passwordInput.setInputType(129);
        layout.addView(passwordInput);

        Button registerBtn = new Button(this);
        registerBtn.setText("Daftar");
        registerBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            String email = emailInput.getText().toString();
            String password = passwordInput.getText().toString();

            if (register(name, email, password)) {
                Toast.makeText(this, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show();
                showScreen(loginScreen);
            } else {
                Toast.makeText(this, "Email sudah terdaftar!", Toast.LENGTH_SHORT).show();
            }
        });
        layout.addView(registerBtn);

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(homeScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createDashboardScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Dashboard Hotel");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        Button filterBtn = new Button(this);
        filterBtn.setText("🔍 Filter Hotel");
        filterBtn.setOnClickListener(v -> showScreen(filterScreen));
        layout.addView(filterBtn);

        Button historyBtn = new Button(this);
        historyBtn.setText("📋 Riwayat Pemesanan");
        historyBtn.setOnClickListener(v -> {
            showScreen(bookingHistoryScreen);
            refreshBookingHistory();
        });
        layout.addView(historyBtn);

        Button reviewBtn = new Button(this);
        reviewBtn.setText("⭐ Ulasan & Rating");
        reviewBtn.setOnClickListener(v -> {
            showScreen(reviewScreen);
            refreshReviews();
        });
        layout.addView(reviewBtn);

        TextView hotelListTitle = new TextView(this);
        hotelListTitle.setText("\nDaftar Hotel:");
        hotelListTitle.setTextSize(18);
        hotelListTitle.setPadding(0, 20, 0, 10);
        layout.addView(hotelListTitle);

        // Hotel list will be added dynamically
        LinearLayout hotelList = new LinearLayout(this);
        hotelList.setOrientation(LinearLayout.VERTICAL);
        hotelList.setId(View.generateViewId());
        layout.addView(hotelList);

        Button logoutBtn = new Button(this);
        logoutBtn.setText("Logout");
        logoutBtn.setOnClickListener(v -> {
            currentUser = null;
            Toast.makeText(this, "Logout berhasil!", Toast.LENGTH_SHORT).show();
            showScreen(homeScreen);
        });
        layout.addView(logoutBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createFilterScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Filter Hotel");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        TextView priceLabel = new TextView(this);
        priceLabel.setText("Harga Minimum:");
        layout.addView(priceLabel);

        EditText minPriceInput = new EditText(this);
        minPriceInput.setHint("0");
        minPriceInput.setInputType(2);
        layout.addView(minPriceInput);

        TextView maxPriceLabel = new TextView(this);
        maxPriceLabel.setText("Harga Maksimum:");
        layout.addView(maxPriceLabel);

        EditText maxPriceInput = new EditText(this);
        maxPriceInput.setHint("10000000");
        maxPriceInput.setInputType(2);
        layout.addView(maxPriceInput);

        TextView ratingLabel = new TextView(this);
        ratingLabel.setText("Rating Minimum (0-5):");
        layout.addView(ratingLabel);

        EditText ratingInput = new EditText(this);
        ratingInput.setHint("0");
        ratingInput.setInputType(2);
        layout.addView(ratingInput);

        TextView facilityLabel = new TextView(this);
        facilityLabel.setText("Fasilitas:");
        layout.addView(facilityLabel);

        String[] facilities = {"Semua", "WiFi", "Kolam Renang", "Gym", "Restaurant", "Spa", "Parking"};
        for (String facility : facilities) {
            Button facilityBtn = new Button(this);
            facilityBtn.setText(facility);
            facilityBtn.setOnClickListener(v -> {
                selectedFacility = facility;
                Toast.makeText(this, "Fasilitas dipilih: " + facility, Toast.LENGTH_SHORT).show();
            });
            layout.addView(facilityBtn);
        }

        Button applyBtn = new Button(this);
        applyBtn.setText("Terapkan Filter");
        applyBtn.setOnClickListener(v -> {
            String minPriceStr = minPriceInput.getText().toString();
            String maxPriceStr = maxPriceInput.getText().toString();
            String ratingStr = ratingInput.getText().toString();

            minPrice = minPriceStr.isEmpty() ? 0 : Integer.parseInt(minPriceStr);
            maxPrice = maxPriceStr.isEmpty() ? 10000000 : Integer.parseInt(maxPriceStr);
            minRating = ratingStr.isEmpty() ? 0 : Integer.parseInt(ratingStr);

            Toast.makeText(this, "Filter diterapkan!", Toast.LENGTH_SHORT).show();
            showScreen(dashboardScreen);
            refreshDashboard();
        });
        layout.addView(applyBtn);

        Button resetBtn = new Button(this);
        resetBtn.setText("Reset Filter");
        resetBtn.setOnClickListener(v -> {
            minPrice = 0;
            maxPrice = 10000000;
            minRating = 0;
            selectedFacility = "Semua";
            minPriceInput.setText("");
            maxPriceInput.setText("");
            ratingInput.setText("");
            Toast.makeText(this, "Filter direset!", Toast.LENGTH_SHORT).show();
        });
        layout.addView(resetBtn);

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(dashboardScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createPropertyDetailScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setId(View.generateViewId());

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(dashboardScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createRoomSelectionScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setId(View.generateViewId());

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> {
            showScreen(propertyDetailScreen);
            refreshPropertyDetail();
        });
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createBookingHistoryScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Riwayat Pemesanan");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        LinearLayout bookingList = new LinearLayout(this);
        bookingList.setOrientation(LinearLayout.VERTICAL);
        bookingList.setId(View.generateViewId());
        layout.addView(bookingList);

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(dashboardScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private ScrollView createReviewScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("Ulasan & Rating");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        LinearLayout reviewList = new LinearLayout(this);
        reviewList.setOrientation(LinearLayout.VERTICAL);
        reviewList.setId(View.generateViewId());
        layout.addView(reviewList);

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(dashboardScreen));
        layout.addView(backBtn);

        scroll.addView(layout);
        scroll.setVisibility(View.GONE);
        return scroll;
    }

    private void refreshDashboard() {
        LinearLayout layout = (LinearLayout) ((ScrollView) dashboardScreen).getChildAt(0);
        LinearLayout hotelList = null;

        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            if (child instanceof LinearLayout && child.getId() != View.NO_ID) {
                hotelList = (LinearLayout) child;
                break;
            }
        }

        if (hotelList != null) {
            hotelList.removeAllViews();

            for (Hotel hotel : getFilteredHotels()) {
                TextView hotelItem = new TextView(this);
                hotelItem.setText("🏨 " + hotel.name + "\n" +
                        "📍 " + hotel.location + "\n" +
                        "💰 Rp " + String.format("%,d", hotel.basePrice) + "\n" +
                        "⭐ " + hotel.rating + "/5");
                hotelItem.setTextSize(14);
                hotelItem.setPadding(15, 15, 15, 15);
                hotelItem.setBackgroundColor(0xFFE8E8E8);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 10);
                hotelItem.setLayoutParams(params);

                hotelItem.setOnClickListener(v -> {
                    selectedHotel = hotel;
                    showScreen(propertyDetailScreen);
                    refreshPropertyDetail();
                });

                hotelList.addView(hotelItem);
            }
        }
    }

    private void refreshPropertyDetail() {
        if (selectedHotel == null) return;

        LinearLayout layout = (LinearLayout) ((ScrollView) propertyDetailScreen).getChildAt(0);
        layout.removeAllViews();

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> showScreen(dashboardScreen));
        layout.addView(backBtn);

        TextView title = new TextView(this);
        title.setText(selectedHotel.name);
        title.setTextSize(24);
        title.setPadding(0, 20, 0, 10);
        layout.addView(title);

        TextView details = new TextView(this);
        details.setText("📍 Lokasi: " + selectedHotel.location + "\n" +
                "⭐ Rating: " + selectedHotel.rating + "/5\n" +
                "💰 Harga mulai: Rp " + String.format("%,d", selectedHotel.basePrice) + "\n\n" +
                "📝 Deskripsi:\n" + selectedHotel.description + "\n\n" +
                "✨ Fasilitas:\n" + String.join(", ", selectedHotel.facilities));
        details.setTextSize(14);
        details.setPadding(0, 10, 0, 20);
        layout.addView(details);

        Button selectRoomBtn = new Button(this);
        selectRoomBtn.setText("Pilih Kamar");
        selectRoomBtn.setOnClickListener(v -> {
            showScreen(roomSelectionScreen);
            refreshRoomSelection();
        });
        layout.addView(selectRoomBtn);
    }

    private void refreshRoomSelection() {
        if (selectedHotel == null) return;

        LinearLayout layout = (LinearLayout) ((ScrollView) roomSelectionScreen).getChildAt(0);
        layout.removeAllViews();

        Button backBtn = new Button(this);
        backBtn.setText("Kembali");
        backBtn.setOnClickListener(v -> {
            showScreen(propertyDetailScreen);
            refreshPropertyDetail();
        });
        layout.addView(backBtn);

        TextView title = new TextView(this);
        title.setText("Pilih Kamar - " + selectedHotel.name);
        title.setTextSize(20);
        title.setPadding(0, 20, 0, 20);
        layout.addView(title);

        for (Room room : selectedHotel.rooms) {
            LinearLayout roomCard = new LinearLayout(this);
            roomCard.setOrientation(LinearLayout.VERTICAL);
            roomCard.setPadding(15, 15, 15, 15);
            roomCard.setBackgroundColor(0xFFE8E8E8);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 10);
            roomCard.setLayoutParams(params);

            TextView roomInfo = new TextView(this);
            roomInfo.setText("🛏️ " + room.name + "\n" +
                    "💰 Rp " + String.format("%,d", room.price) + "/malam\n" +
                    "📐 " + room.description);
            roomInfo.setTextSize(14);
            roomCard.addView(roomInfo);

            Button bookBtn = new Button(this);
            bookBtn.setText("Pesan Kamar Ini");
            bookBtn.setOnClickListener(v -> {
                selectedRoom = room;
                bookRoom();
            });
            roomCard.addView(bookBtn);

            layout.addView(roomCard);
        }
    }

    private void refreshBookingHistory() {
        LinearLayout layout = (LinearLayout) ((ScrollView) bookingHistoryScreen).getChildAt(0);
        LinearLayout bookingList = null;

        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            if (child instanceof LinearLayout && child.getId() != View.NO_ID) {
                bookingList = (LinearLayout) child;
                break;
            }
        }

        if (bookingList != null) {
            bookingList.removeAllViews();

            List<Booking> userBookings = getUserBookings();

            if (userBookings.isEmpty()) {
                TextView empty = new TextView(this);
                empty.setText("Belum ada riwayat pemesanan");
                empty.setTextSize(14);
                empty.setPadding(0, 20, 0, 20);
                bookingList.addView(empty);
            } else {
                for (Booking booking : userBookings) {
                    TextView bookingItem = new TextView(this);
                    bookingItem.setText("🏨 " + booking.hotelName + "\n" +
                            "🛏️ " + booking.roomName + "\n" +
                            "💰 Rp " + String.format("%,d", booking.price) + "\n" +
                            "📅 " + booking.date);
                    bookingItem.setTextSize(14);
                    bookingItem.setPadding(15, 15, 15, 15);
                    bookingItem.setBackgroundColor(0xFFE8E8E8);

                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    params.setMargins(0, 0, 0, 10);
                    bookingItem.setLayoutParams(params);

                    bookingList.addView(bookingItem);
                }
            }
        }
    }

    private void refreshReviews() {
        LinearLayout layout = (LinearLayout) ((ScrollView) reviewScreen).getChildAt(0);
        LinearLayout reviewList = null;

        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            if (child instanceof LinearLayout && child.getId() != View.NO_ID) {
                reviewList = (LinearLayout) child;
                break;
            }
        }

        if (reviewList != null) {
            reviewList.removeAllViews();

            if (reviews.isEmpty()) {
                // Add sample reviews
                reviews.add(new Review("Grand Luxury Hotel", "user1@example.com", 5, "Hotel sangat bagus dan pelayanan memuaskan!"));
                reviews.add(new Review("Beach Resort Paradise", "user2@example.com", 5, "Pantai yang indah, kamar bersih dan nyaman"));
                reviews.add(new Review("Comfort Inn", "user3@example.com", 4, "Harga terjangkau dengan fasilitas yang baik"));
            }

            for (Review review : reviews) {
                TextView reviewItem = new TextView(this);
                reviewItem.setText("🏨 " + review.hotelName + "\n" +
                        "👤 " + review.userName + "\n" +
                        "⭐ " + review.rating + "/5\n" +
                        "💬 " + review.comment);
                reviewItem.setTextSize(14);
                reviewItem.setPadding(15, 15, 15, 15);
                reviewItem.setBackgroundColor(0xFFE8E8E8);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 10);
                reviewItem.setLayoutParams(params);

                reviewList.addView(reviewItem);
            }
        }
    }

    private void bookRoom() {
        if (selectedHotel == null || selectedRoom == null) return;

        Booking booking = new Booking(
                currentUser,
                selectedHotel.name,
                selectedRoom.name,
                selectedRoom.price,
                "24 Januari 2026"
        );
        bookings.add(booking);

        Toast.makeText(this, "Pemesanan berhasil!\n" + selectedRoom.name + " di " + selectedHotel.name,
                Toast.LENGTH_LONG).show();

        showScreen(bookingHistoryScreen);
        refreshBookingHistory();
    }

    private List<Hotel> getFilteredHotels() {
        List<Hotel> filtered = new ArrayList<>();

        for (Hotel hotel : hotels) {
            if (hotel.basePrice >= minPrice && hotel.basePrice <= maxPrice &&
                    hotel.rating >= minRating) {

                if (selectedFacility.equals("Semua")) {
                    filtered.add(hotel);
                } else {
                    for (String facility : hotel.facilities) {
                        if (facility.equals(selectedFacility)) {
                            filtered.add(hotel);
                            break;
                        }
                    }
                }
            }
        }

        return filtered;
    }

    private List<Booking> getUserBookings() {
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.userName.equals(currentUser)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }

    private boolean login(String email, String password) {
        for (User user : users) {
            if (user.email.equals(email) && user.password.equals(password)) {
                currentUser = email;
                return true;
            }
        }
        return false;
    }

    private boolean register(String name, String email, String password) {
        for (User user : users) {
            if (user.email.equals(email)) {
                return false;
            }
        }
        users.add(new User(name, email, password));
        return true;
    }

    private void showScreen(ScrollView screen) {
        homeScreen.setVisibility(View.GONE);
        loginScreen.setVisibility(View.GONE);
        registerScreen.setVisibility(View.GONE);
        dashboardScreen.setVisibility(View.GONE);
        filterScreen.setVisibility(View.GONE);
        propertyDetailScreen.setVisibility(View.GONE);
        roomSelectionScreen.setVisibility(View.GONE);
        bookingHistoryScreen.setVisibility(View.GONE);
        reviewScreen.setVisibility(View.GONE);

        screen.setVisibility(View.VISIBLE);
    }

    // Data classes
    static class User {
        String name, email, password;
        User(String name, String email, String password) {
            this.name = name;
            this.email = email;
            this.password = password;
        }
    }

    static class Hotel {
        String name, location, description;
        int basePrice;
        float rating;
        String[] facilities;
        Room[] rooms;

        Hotel(String name, String location, int basePrice, float rating,
              String[] facilities, String description, Room[] rooms) {
            this.name = name;
            this.location = location;
            this.basePrice = basePrice;
            this.rating = rating;
            this.facilities = facilities;
            this.description = description;
            this.rooms = rooms;
        }
    }

    static class Room {
        String name, description;
        int price;

        Room(String name, int price, String description) {
            this.name = name;
            this.price = price;
            this.description = description;
        }
    }

    static class Booking {
        String userName, hotelName, roomName, date;
        int price;

        Booking(String userName, String hotelName, String roomName, int price, String date) {
            this.userName = userName;
            this.hotelName = hotelName;
            this.roomName = roomName;
            this.price = price;
            this.date = date;
        }
    }

    static class Review {
        String hotelName, userName, comment;
        int rating;

        Review(String hotelName, String userName, int rating, String comment) {
            this.hotelName = hotelName;
            this.userName = userName;
            this.rating = rating;
            this.comment = comment;
        }
    }
}