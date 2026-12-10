package com.google.i18n.phonenumbers.internal;

import com.google.i18n.phonenumbers.Phonemetadata;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class RegexBasedMatcher implements MatcherApi {

    /* JADX INFO: renamed from: a */
    private final RegexCache f93228a = new RegexCache(100);

    private RegexBasedMatcher() {
    }

    /* JADX INFO: renamed from: b */
    public static MatcherApi m87686b() {
        return new RegexBasedMatcher();
    }

    /* JADX INFO: renamed from: c */
    private static boolean m87687c(CharSequence charSequence, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(charSequence);
        if (!matcher.lookingAt()) {
            return false;
        }
        if (matcher.matches()) {
            return true;
        }
        return z2;
    }

    @Override // com.google.i18n.phonenumbers.internal.MatcherApi
    /* JADX INFO: renamed from: a */
    public boolean mo87685a(CharSequence charSequence, Phonemetadata.PhoneNumberDesc phoneNumberDesc, boolean z2) {
        String strM87650a = phoneNumberDesc.m87650a();
        if (strM87650a.length() == 0) {
            return false;
        }
        return m87687c(charSequence, this.f93228a.m87688a(strM87650a), z2);
    }
}
