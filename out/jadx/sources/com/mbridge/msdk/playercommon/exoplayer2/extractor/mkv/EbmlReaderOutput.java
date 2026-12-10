package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
interface EbmlReaderOutput {
    public static final int TYPE_BINARY = 4;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_MASTER = 1;
    public static final int TYPE_STRING = 3;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_UNSIGNED_INT = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ElementType {
    }

    void binaryElement(int i3, int i4, ExtractorInput extractorInput) throws InterruptedException, IOException;

    void endMasterElement(int i3) throws ParserException;

    void floatElement(int i3, double d3) throws ParserException;

    int getElementType(int i3);

    void integerElement(int i3, long j3) throws ParserException;

    boolean isLevel1Element(int i3);

    void startMasterElement(int i3, long j3, long j4) throws ParserException;

    void stringElement(int i3, String str) throws ParserException;
}
