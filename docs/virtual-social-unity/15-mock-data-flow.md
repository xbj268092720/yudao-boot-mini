# 15 Mock Data Flow

## Purpose

Keep the first visible Unity flow close to a real data-driven architecture even before backend integration starts.

## Current shape

- local JSON files live in `Assets/RuntimeAssets/Mock/`
- `MockHomeAssetLoader` attempts to parse those files
- `MockHomeGateway` uses parsed data first and falls back to in-code defaults

## Benefits

- mock data shape is visible outside code
- later migration to local config or remote config is easier
- browser prototype and Unity runtime can stay aligned around the same content model

## Current files

- `dashboard.json`
- `feed.json`
