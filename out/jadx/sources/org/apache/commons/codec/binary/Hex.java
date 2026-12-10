package org.apache.commons.codec.binary;

import com.json.C14170v8;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;

/* JADX INFO: loaded from: classes10.dex */
public class Hex implements BinaryEncoder, BinaryDecoder {

    /* JADX INFO: renamed from: b */
    public static final Charset f184387b = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: c */
    private static final char[] f184388c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: d */
    private static final char[] f184389d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    private final Charset f184390a;

    public String toString() {
        return super.toString() + "[charsetName=" + this.f184390a + C14170v8.i.f104248e;
    }
}
