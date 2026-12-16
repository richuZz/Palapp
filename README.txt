പാലാപ്പ് - Android APK ഉണ്ടാക്കുന്ന വിധം

1. Android Studio ഇൻസ്റ്റാൾ ചെയ്യുക (developer.android.com/studio).
2. Android Studio തുറക്കുക -> Open -> ഈ "palapp-android" ഫോൾഡർ തിരഞ്ഞെടുക്കുക.
3. ആദ്യ തുറക്കലിൽ അത് Gradle ഡൗൺലോഡ് ചെയ്യും; കുറച്ച് മിനിറ്റ് എടുക്കും. Accept/Install എന്ന് വന്നാൽ അംഗീകരിക്കുക.
4. മുകളിലെ മെനു: Build -> Build Bundle(s) / APK(s) -> Build APK(s).
5. പൂർത്തിയാകുമ്പോൾ "locate" ക്ലിക്ക് ചെയ്യുക. app/build/outputs/apk/debug/app-debug.apk എന്ന ഫയൽ കിട്ടും.
6. ആ APK ഫോണിലേക്ക് മാറ്റി തുറന്ന് ഇൻസ്റ്റാൾ ചെയ്യുക (Unknown sources അനുവദിക്കണം).

ഡാറ്റ ഫോണിൽ മാത്രം സേവ് ആകും. ആപ്പ് അപ്ഡേറ്റ് ചെയ്താലും ഡാറ്റ നിലനിൽക്കും; ആപ്പ് uninstall ചെയ്താൽ ഡാറ്റ പോകും.
