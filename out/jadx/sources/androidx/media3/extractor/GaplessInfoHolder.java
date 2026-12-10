package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class GaplessInfoHolder {

    /* JADX INFO: renamed from: c */
    private static final Pattern f44051c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f44052a = -1;

    /* JADX INFO: renamed from: b */
    public int f44053b = -1;

    /* JADX INFO: renamed from: b */
    private boolean m37291b(String str) {
        Matcher matcher = f44051c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i3 = Integer.parseInt((String) Util.m32999i(matcher.group(1)), 16);
            int i4 = Integer.parseInt((String) Util.m32999i(matcher.group(2)), 16);
            if (i3 <= 0 && i4 <= 0) {
                return false;
            }
            this.f44052a = i3;
            this.f44053b = i4;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m37292a() {
        return (this.f44052a == -1 || this.f44053b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m37293c(Metadata metadata) {
        for (int i3 = 0; i3 < metadata.m32107e(); i3++) {
            Metadata.Entry entryM32106d = metadata.m32106d(i3);
            if (entryM32106d instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM32106d;
                if ("iTunSMPB".equals(commentFrame.f44329d) && m37291b(commentFrame.f44330f)) {
                    return true;
                }
            } else if (entryM32106d instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM32106d;
                if ("com.apple.iTunes".equals(internalFrame.f44341c) && "iTunSMPB".equals(internalFrame.f44342d) && m37291b(internalFrame.f44343f)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37294d(int i3) {
        int i4 = i3 >> 12;
        int i5 = i3 & 4095;
        if (i4 <= 0 && i5 <= 0) {
            return false;
        }
        this.f44052a = i4;
        this.f44053b = i5;
        return true;
    }
}
