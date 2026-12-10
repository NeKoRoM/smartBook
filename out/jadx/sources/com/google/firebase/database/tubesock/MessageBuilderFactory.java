package com.google.firebase.database.tubesock;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class MessageBuilderFactory {

    static class BinaryBuilder implements Builder {

        /* JADX INFO: renamed from: b */
        private int f90865b = 0;

        /* JADX INFO: renamed from: a */
        private List f90864a = new ArrayList();

        BinaryBuilder() {
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        /* JADX INFO: renamed from: a */
        public boolean mo84886a(byte[] bArr) {
            this.f90864a.add(bArr);
            this.f90865b += bArr.length;
            return true;
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        /* JADX INFO: renamed from: b */
        public WebSocketMessage mo84887b() {
            byte[] bArr = new byte[this.f90865b];
            int length = 0;
            for (int i3 = 0; i3 < this.f90864a.size(); i3++) {
                byte[] bArr2 = (byte[]) this.f90864a.get(i3);
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return new WebSocketMessage(bArr);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    interface Builder {
        /* JADX INFO: renamed from: a */
        boolean mo84886a(byte[] bArr);

        /* JADX INFO: renamed from: b */
        WebSocketMessage mo84887b();
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class TextBuilder implements Builder {

        /* JADX INFO: renamed from: c */
        private static ThreadLocal f90866c = new ThreadLocal<CharsetDecoder>() { // from class: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CharsetDecoder initialValue() {
                CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
                charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
                return charsetDecoderNewDecoder;
            }
        };

        /* JADX INFO: renamed from: d */
        private static ThreadLocal f90867d = new ThreadLocal<CharsetEncoder>() { // from class: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CharsetEncoder initialValue() {
                CharsetEncoder charsetEncoderNewEncoder = Charset.forName("UTF8").newEncoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                charsetEncoderNewEncoder.onMalformedInput(codingErrorAction);
                charsetEncoderNewEncoder.onUnmappableCharacter(codingErrorAction);
                return charsetEncoderNewEncoder;
            }
        };

        /* JADX INFO: renamed from: a */
        private StringBuilder f90868a = new StringBuilder();

        /* JADX INFO: renamed from: b */
        private ByteBuffer f90869b;

        TextBuilder() {
        }

        /* JADX INFO: renamed from: c */
        private String m84888c(byte[] bArr) {
            try {
                return ((CharsetDecoder) f90866c.get()).decode(ByteBuffer.wrap(bArr)).toString();
            } catch (CharacterCodingException unused) {
                return null;
            }
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        /* JADX INFO: renamed from: a */
        public boolean mo84886a(byte[] bArr) {
            String strM84888c = m84888c(bArr);
            if (strM84888c == null) {
                return false;
            }
            this.f90868a.append(strM84888c);
            return true;
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        /* JADX INFO: renamed from: b */
        public WebSocketMessage mo84887b() {
            if (this.f90869b != null) {
                return null;
            }
            return new WebSocketMessage(this.f90868a.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    static Builder m84885a(byte b3) {
        return b3 == 2 ? new BinaryBuilder() : new TextBuilder();
    }
}
