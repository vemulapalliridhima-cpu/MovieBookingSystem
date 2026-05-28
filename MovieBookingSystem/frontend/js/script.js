let seats = document.querySelectorAll(".seat");

let countText = document.getElementById("count");

let totalText = document.getElementById("total");

let ticketPrice = 150;

seats.forEach(function(seat){

    seat.addEventListener("click", function(){

        seat.classList.toggle("selected");

        let selectedSeats =
        document.querySelectorAll(".selected");

        let count = selectedSeats.length;

        countText.innerText =
        "Selected Seats: " + count;

        totalText.innerText =
        "Total Price: ₹" + (count * ticketPrice);

    });

});
function searchMovie(){

    let input =
    document.getElementById("search").value.toLowerCase();

    let cards =
    document.querySelectorAll(".movie-card");

    cards.forEach(function(card){
        let title =
        card.querySelector("h2").innerText.toLowerCase();
        if(title.includes(input)){

            card.style.display = "block";

        }
        else{
            card.style.display = "none";
        }
    });
}
function confirmBooking(){

    alert("🎉 Booking Confirmed Successfully!");

    window.location.href = "confirmation.html";

}