package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Queues;
import java.util.Deque;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
final class TrieParser {

    /* JADX INFO: renamed from: a */
    private static final Joiner f94079a = Joiner.m79244i("");

    /* JADX INFO: renamed from: a */
    private static int m88896a(Deque deque, CharSequence charSequence, int i3, ImmutableMap.Builder builder) {
        int length = charSequence.length();
        char cCharAt = 0;
        int i4 = i3;
        while (i4 < length && (cCharAt = charSequence.charAt(i4)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i4++;
        }
        deque.push(m88898c(charSequence.subSequence(i3, i4)));
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            String strM79248e = f94079a.m79248e(deque);
            if (strM79248e.length() > 0) {
                builder.mo80170g(strM79248e, PublicSuffixType.m88893b(cCharAt));
            }
        }
        int iM88896a = i4 + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iM88896a < length) {
                iM88896a += m88896a(deque, charSequence, iM88896a, builder);
                if (charSequence.charAt(iM88896a) == '?' || charSequence.charAt(iM88896a) == ',') {
                    iM88896a++;
                    break;
                }
            }
        }
        deque.pop();
        return iM88896a - i3;
    }

    /* JADX INFO: renamed from: b */
    static ImmutableMap m88897b(CharSequence charSequence) {
        ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
        int length = charSequence.length();
        int iM88896a = 0;
        while (iM88896a < length) {
            iM88896a += m88896a(Queues.m80920a(), charSequence, iM88896a, builderM80231a);
        }
        return builderM80231a.mo80169d();
    }

    /* JADX INFO: renamed from: c */
    private static CharSequence m88898c(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }
}
