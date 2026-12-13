const API_BASE_URL = "http://localhost:8080";

const RAZORPAY_KEY_ID = "rzp_test_TT9RoTrPtNwGrx";

const bookingId = 101;
const amount = 499;

const payButton = document.getElementById("payButton");
const status = document.getElementById("status");


function updateStatus(message) {
    status.textContent = message;
}


payButton.addEventListener("click", async () => {

    try {

        payButton.disabled = true;

        updateStatus("Creating payment order...");


        // 1. Create Razorpay order
        const response = await fetch(
            `${API_BASE_URL}/api/payments/orders`,
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    bookingId: bookingId,
                    amount: amount
                })
            }
        );


        if (!response.ok) {
            throw new Error("Failed to create payment order");
        }


        const order = await response.json();

        console.log("Payment Order:", order);


        updateStatus("Opening Razorpay Checkout...");


        // 2. Open Razorpay Checkout
        const options = {

            key: RAZORPAY_KEY_ID,

            amount: amount * 100,

            currency: "INR",

            name: "KalaGrid",

            description: "Movie Ticket Booking",

            order_id: order.razorpayOrderId,


            handler: async function (paymentResponse) {

                console.log(
                    "Razorpay Payment Response:",
                    paymentResponse
                );


                updateStatus(
                    "Payment completed. Verifying..."
                );


                // 3. Verify payment
                const verifyResponse = await fetch(
                    `${API_BASE_URL}/api/payments/verify`,
                    {
                        method: "POST",

                        headers: {
                            "Content-Type": "application/json"
                        },

                        body: JSON.stringify({

                            razorpayOrderId:
                                paymentResponse.razorpay_order_id,

                            razorpayPaymentId:
                                paymentResponse.razorpay_payment_id,

                            razorpaySignature:
                                paymentResponse.razorpay_signature
                        })
                    }
                );


                const verified =
                    await verifyResponse.json();


                if (verified) {

                    updateStatus(
                        "✅ Payment successful and verified!"
                    );

                    alert(
                        "Payment successful!"
                    );

                } else {

                    updateStatus(
                        "❌ Payment verification failed."
                    );

                }
            },


            prefill: {

                name: "Test User",

                email: "test@example.com",

                contact: "9999999999"
            },


            theme: {

                color: "#2563eb"
            }
        };


        const razorpay =
            new Razorpay(options);


        razorpay.open();


        razorpay.on(
            "payment.failed",
            function (response) {

                console.error(
                    "Payment Failed:",
                    response.error
                );

                updateStatus(
                    "❌ Payment failed."
                );

                payButton.disabled = false;
            }
        );


    } catch (error) {

        console.error(error);

        updateStatus(
            "❌ Unable to create payment."
        );

        payButton.disabled = false;
    }
});