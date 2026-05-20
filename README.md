# Reactive Android System Event Telemetry Monitor 📡

A high-performance, event-driven Android application built natively in **Kotlin** that captures and visualizes global system broadcast intents in real-time. 

By leveraging dynamic, context-registered `BroadcastReceiver` nodes, the application monitors critical hardware states—including battery dynamics, peripheral connectivity (WiFi/Bluetooth), network adapters, and screen states—without generating structural lifecycle overhead.

---

## 🛠️ Technical Stack & Architecture

*   **Language:** Kotlin (100% Type-safe)
*   **Asynchronous Messaging Engine:** Native Android Inter-Process Communication (IPC) via `BroadcastReceiver`
*   **Registration Context:** Dynamic/Runtime context-registered receiver architecture (`registerReceiver`) optimized for system energy footprint reduction.
*   **UI Layout:** Modern Material Design Framework with a responsive, high-contrast dark palette (`#0F172A`) structured inside isolated `CardView` modules and `ScrollView`.

---

## 🚀 Key Monitored System Events (Intent Filters)

The application hooks directly into the Android system pipeline by filtering the following global intents simultaneously:

| Intent Action Filter | System Trigger Component | UI Update / Action Result |
| :--- | :--- | :--- |
| `Intent.ACTION_BATTERY_CHANGED` | Power Management System | Live Percentage Calculation & Progress Updates |
| `Intent.ACTION_POWER_CONNECTED` | Hardware Power Interface | Visual Alert Indicator & Charging Icon Toggle |
| `Intent.ACTION_POWER_DISCONNECTED` | Hardware Power Interface | Reverts to Battery Metric Telemetry |
| `WifiManager.WIFI_STATE_CHANGED_ACTION` | Network Interface Layer | Monitors state switches (Enabled / Disabled) |
| `BluetoothAdapter.ACTION_STATE_CHANGED`| Wireless Peripheral Controller | Intercepts Bluetooth radio power changes |
| `Intent.ACTION_AIRPLANE_MODE_CHANGED` | Global Telephony Plane | Evaluates state flags to check RF silence |
| `android.location.PROVIDERS_CHANGED` | Location Services Stack | Detects toggle anomalies in GPS/Network Providers |
| `ConnectivityManager.CONNECTIVITY_ACTION`| System Network Transport | Captures base internet accessibility alterations |

---

## 📐 Internal Architecture & Data Flow

```mermaid
graph LR
    OS[Android OS Core Kernel] -- Publishes Broadcast System Intent --> IR[IntentFilter Matrix]
    IR --> MR[MyReceiver: BroadcastReceiver]
    MR --> Parse{Evaluate Action Type}
    Parse -->|Extract Extras| Bat[Compute Battery % via Extra Level]
    Parse -->|State Evaluation| UI[Invoke Thread-safe Companion UI Updates]
    UI --> Dash[Update Live Dashboard State & Timestamp]
