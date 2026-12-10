package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface TrackSelection {

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    Format getFormat(int i3);

    int getIndexInTrackGroup(int i3);

    TrackGroup getTrackGroup();

    /* JADX INFO: renamed from: i */
    int mo70852i(Format format);

    int indexOf(int i3);

    int length();
}
