package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.id3.CommentFrame;
import com.monetization.ads.exo.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public final class ha0 {

    /* JADX INFO: renamed from: c */
    private static final Pattern f153123c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f153124a = -1;

    /* JADX INFO: renamed from: b */
    public int f153125b = -1;

    /* JADX INFO: renamed from: a */
    private boolean m136932a(String str) {
        Matcher matcher = f153123c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i3 = u12.f159069a;
            int i4 = Integer.parseInt(strGroup, 16);
            int i5 = Integer.parseInt(matcher.group(2), 16);
            if (i4 <= 0 && i5 <= 0) {
                return false;
            }
            this.f153124a = i4;
            this.f153125b = i5;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136933a(Metadata metadata) {
        for (int i3 = 0; i3 < metadata.m116246c(); i3++) {
            Metadata.Entry entryM116243a = metadata.m116243a(i3);
            if (entryM116243a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM116243a;
                if ("iTunSMPB".equals(commentFrame.f127539d) && m136932a(commentFrame.f127540e)) {
                    return;
                }
            } else if (entryM116243a instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM116243a;
                if ("com.apple.iTunes".equals(internalFrame.f127546c) && "iTunSMPB".equals(internalFrame.f127547d) && m136932a(internalFrame.f127548e)) {
                    return;
                }
            } else {
                continue;
            }
        }
    }
}
