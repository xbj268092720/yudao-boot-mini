# 06 SDK Readiness Checklist

## Objective

Start SDK preparation in parallel with foundation development so schedule risk does not pile up later.

## Required SDK categories

- login
- IM
- RTC
- payment
- real-name verification
- push
- object storage upload

## Readiness checklist

### Login

- vendor selected
- Android package name reserved
- callback configuration confirmed
- privacy text prepared

### IM

- provider selected
- app key available
- token issuing backend API planned
- conversation model confirmed

### RTC

- provider selected
- app id available
- token issuing backend API planned
- room lifecycle and timeout strategy confirmed

### Payment

- WeChat merchant readiness
- Alipay merchant readiness
- backend order and callback flow confirmed
- test environment and real environment separation confirmed

### Real-name verification

- provider selected
- Android SDK access confirmed
- backend ticketing and query APIs planned
- audit and compliance owner identified

### Push

- channel strategy chosen
- vendor account readiness confirmed
- client registration callback reserved

### Upload

- OSS or object storage account ready
- temporary credential mode selected
- upload path naming rule confirmed

## Immediate first action

Create a shared table with:

- SDK name
- account owner
- application id
- sandbox status
- production status
- backend dependency
- client dependency

Without this table, integration work usually blocks in the middle rather than at the beginning.
