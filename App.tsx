import React from 'react';
import {
  SafeAreaView,
  Text,
  View,
  StyleSheet,
} from 'react-native';

export default function App() {
  return (
    <SafeAreaView style={styles.container}>
      <Text style={styles.title}>Fake SMS Detector</Text>

      <View style={styles.statusBox}>
        <Text style={styles.statusText}>🟢 Protection Active</Text>
      </View>

      <View style={styles.infoBox}>
        <Text style={styles.infoText}>
          The app is running in background and monitoring incoming SMS.
        </Text>
        <Text style={styles.infoText}>
          You will get a popup + notification if a scam message is detected.
        </Text>
      </View>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 25,
    backgroundColor: '#f5f6fa',
    justifyContent: 'center',
  },

  title: {
    fontSize: 30,
    fontWeight: 'bold',
    textAlign: 'center',
    marginBottom: 30,
  },

  statusBox: {
    backgroundColor: '#d4edda',
    padding: 20,
    borderRadius: 12,
    alignItems: 'center',
  },

  statusText: {
    fontSize: 20,
    color: '#155724',
    fontWeight: 'bold',
  },

  infoBox: {
    marginTop: 30,
    padding: 15,
  },

  infoText: {
    textAlign: 'center',
    fontSize: 16,
    color: '#555',
    marginTop: 10,
  },
});