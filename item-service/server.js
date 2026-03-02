require("dotenv").config();
const express = require("express");
const cors = require("cors");
const pool = require("./Database/db");

const app = express();
app.use(cors());
app.use(express.json());

// Health check
app.get("/", (req, res) => res.json({ service: "item-service", status: "ok" }));

// GET /items
app.get("/items", async (req, res) => {
  try {
    const [rows] = await pool.query("SELECT id, name, price, created_at FROM items ORDER BY id DESC");
    res.json(rows);
  } catch (err) {
    console.error(err);
    res.status(500).json({ error: "Database error" });
  }
});

// GET /items/:id
app.get("/items/:id", async (req, res) => {
  try {
    const id = Number(req.params.id);
    if (!Number.isInteger(id)) return res.status(400).json({ error: "Invalid id" });

    const [rows] = await pool.query(
      "SELECT id, name, price, created_at FROM items WHERE id = ?",
      [id]
    );

    if (rows.length === 0) return res.status(404).json({ error: "Item not found" });
    res.json(rows[0]);
  } catch (err) {
    console.error(err);
    res.status(500).json({ error: "Database error" });
  }
});

// POST /items
app.post("/items", async (req, res) => {
  try {
    const { name, price } = req.body;

    if (!name || typeof name !== "string") {
      return res.status(400).json({ error: "name is required and must be a string" });
    }
    if (price === undefined || typeof price !== "number") {
      return res.status(400).json({ error: "price is required and must be a number" });
    }

    const [result] = await pool.query(
      "INSERT INTO items (name, price) VALUES (?, ?)",
      [name.trim(), price]
    );

    const insertedId = result.insertId;
    const [rows] = await pool.query(
      "SELECT id, name, price, created_at FROM items WHERE id = ?",
      [insertedId]
    );

    res.status(201).json(rows[0]);
  } catch (err) {
    console.error(err);
    res.status(500).json({ error: "Database error" });
  }
});

const PORT = Number(process.env.PORT || 8081);
app.listen(PORT, () => console.log(`Item service running on port ${PORT}`));