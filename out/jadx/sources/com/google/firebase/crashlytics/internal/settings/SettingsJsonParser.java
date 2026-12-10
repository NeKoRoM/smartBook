package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class SettingsJsonParser {

    /* JADX INFO: renamed from: a */
    private final CurrentTimeProvider f89906a;

    SettingsJsonParser(CurrentTimeProvider currentTimeProvider) {
        this.f89906a = currentTimeProvider;
    }

    /* JADX INFO: renamed from: a */
    private static SettingsJsonTransform m83662a(int i3) {
        if (i3 == 3) {
            return new SettingsV3JsonTransform();
        }
        Logger.m82701f().m82704d("Could not determine SettingsJsonTransform for settings version " + i3 + ". Using default settings values.");
        return new DefaultSettingsJsonTransform();
    }

    /* JADX INFO: renamed from: b */
    public Settings m83663b(JSONObject jSONObject) {
        return m83662a(jSONObject.getInt("settings_version")).mo83630a(this.f89906a, jSONObject);
    }
}
