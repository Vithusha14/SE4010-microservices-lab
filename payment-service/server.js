import express from "express";

const app = express();
const port = 8083;

app.use(express.json());

let payments = [];
let idCounter = 1;

// GET /payments
app.get("/payments", (req, res) => {
  res.json(payments);
});

// POST /payments/process
app.post("/payments/process", (req, res) => {
  const payment = {
    id: idCounter++,
    ...req.body,
    status: "SUCCESS",
  };

  payments.push(payment);
  res.status(201).json(payment);
});

// GET /payments/:id
app.get("/payments/:id", (req, res) => {
  const id = parseInt(req.params.id);
  const payment = payments.find((p) => p.id === id);

  if (!payment) {
    return res.status(404).json({ message: "Payment not found" });
  }

  res.json(payment);
});

app.listen(port, () => {
  console.log(`Payment service running on port ${port}`);
});