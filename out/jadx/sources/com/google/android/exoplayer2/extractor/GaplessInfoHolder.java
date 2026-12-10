package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class GaplessInfoHolder {

    /* JADX INFO: renamed from: c */
    private static final Pattern f75307c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f75308a = -1;

    /* JADX INFO: renamed from: b */
    public int f75309b = -1;

    /* JADX INFO: renamed from: b */
    private boolean m69374b(String str) {
        Matcher matcher = f75307c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i3 = Integer.parseInt((String) Util.m74036j(matcher.group(1)), 16);
            int i4 = Integer.parseInt((String) Util.m74036j(matcher.group(2)), 16);
            if (i3 <= 0 && i4 <= 0) {
                return false;
            }
            this.f75308a = i3;
            this.f75309b = i4;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m69375a() {
        return (this.f75308a == -1 || this.f75309b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m69376c(Metadata metadata) {
        for (int i3 = 0; i3 < metadata.m70272e(); i3++) {
            Metadata.Entry entryM70271d = metadata.m70271d(i3);
            if (entryM70271d instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM70271d;
                if ("iTunSMPB".equals(commentFrame.f76609d) && m69374b(commentFrame.f76610f)) {
                    return true;
                }
            } else if (entryM70271d instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM70271d;
                if ("com.apple.iTunes".equals(internalFrame.f76621c) && "iTunSMPB".equals(internalFrame.f76622d) && m69374b(internalFrame.f76623f)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m69377d(int i3) {
        int i4 = i3 >> 12;
        int i5 = i3 & 4095;
        if (i4 <= 0 && i5 <= 0) {
            return false;
        }
        this.f75308a = i4;
        this.f75309b = i5;
        return true;
    }
}
