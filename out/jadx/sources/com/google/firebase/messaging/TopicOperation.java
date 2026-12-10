package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class TopicOperation {

    /* JADX INFO: renamed from: d */
    private static final Pattern f91232d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    private final String f91233a;

    /* JADX INFO: renamed from: b */
    private final String f91234b;

    /* JADX INFO: renamed from: c */
    private final String f91235c;

    private TopicOperation(String str, String str2) {
        this.f91233a = m85491d(str2, str);
        this.f91234b = str;
        this.f91235c = str + "!" + str2;
    }

    /* JADX INFO: renamed from: a */
    static TopicOperation m85490a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new TopicOperation(strArrSplit[0], strArrSplit[1]);
    }

    /* JADX INFO: renamed from: d */
    private static String m85491d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f91232d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public String m85492b() {
        return this.f91234b;
    }

    /* JADX INFO: renamed from: c */
    public String m85493c() {
        return this.f91233a;
    }

    /* JADX INFO: renamed from: e */
    public String m85494e() {
        return this.f91235c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TopicOperation)) {
            return false;
        }
        TopicOperation topicOperation = (TopicOperation) obj;
        return this.f91233a.equals(topicOperation.f91233a) && this.f91234b.equals(topicOperation.f91234b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f91234b, this.f91233a);
    }
}
