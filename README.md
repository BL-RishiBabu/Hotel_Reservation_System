# Hotel Reservation System

## Overview

A Java-based Hotel Reservation System for BridgeLabz that allows users to add hotels, define weekday/weekend rates, include loyalty reward pricing, and find the best hotel choice for a given date range.

## Problem Statement

A hotel chain operating in Miami offers reservation services online through three hotels: Lakewood, Bridgewood, and Ridgewood. Each hotel has separate weekday and weekend rates for regular customers and reward customers, plus a customer rating. The system must choose the cheapest hotel, the best rated hotel, or the cheapest best rated hotel based on the input date range and customer type.

## Hotel Data

- Lakewood
  - Rating: 3
  - Regular customer rate: Weekday 110, Weekend 90
  - Reward customer rate: Weekday 80, Weekend 80

- Bridgewood
  - Rating: 4
  - Regular customer rate: Weekday 160, Weekend 60
  - Reward customer rate: Weekday 110, Weekend 50

- Ridgewood
  - Rating: 5
  - Regular customer rate: Weekday 220, Weekend 150
  - Reward customer rate: Weekday 150, Weekend 100

## Key Features

- Add hotels along with name, rating, and customer-specific rates
- Support both regular and reward customer pricing
- Handle weekday and weekend rate calculation
- Find the cheapest hotel for a given date range
- Find the cheapest best rated hotel for regular and reward customers
- Find the best rated hotel for a given date range
- Implement search and selection logic using Java Streams

## Use Cases

1. Add hotel details with regular customer rates
2. Add weekday and weekend rates for each hotel
3. Add reward customer special rates as part of a loyalty program
4. Find the cheapest hotel for a specific date range
5. Find the best rated hotel for a specific date range
6. Find the cheapest best rated hotel for a given date range
7. Find the cheapest best rated hotel separately for regular and reward customers

## Example Input / Output

- Input: `15Sep2020, 16Sep2020`
  - Output: `Lakewood` as the cheapest hotel

- Input: `11Sep2020, 12Sep2020`
  - Output: `Bridgewood` as the cheapest best rated hotel

- Input: `26Aug2020, 27Aug2020` for a reward customer
  - Output: `Bridgewood` as the cheapest best rated hotel for reward customers

## Technology

- Java
- Java Streams
- Object-oriented design

## Outcome

This project demonstrates the ability to:

- work with Git
- identify classes and attributes
- model class behavior
- write logical code
- use Java Streams for collection processing
