package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.AbstractIterator;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.Iterator;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class CharSource {

    /* JADX INFO: loaded from: classes10.dex */
    private final class AsByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        final Charset f87822a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharSource f87823b;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return new ReaderInputStream(this.f87823b.mo81527a(), this.f87822a, Segment.SIZE);
        }

        public String toString() {
            String string = this.f87823b.toString();
            String strValueOf = String.valueOf(this.f87822a);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 15 + strValueOf.length());
            sb.append(string);
            sb.append(".asByteSource(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class CharSequenceCharSource extends CharSource {

        /* JADX INFO: renamed from: b */
        private static final Splitter f87824b = Splitter.m79339j("\r\n|\n|\r");

        /* JADX INFO: renamed from: a */
        protected final CharSequence f87825a;

        /* JADX INFO: renamed from: com.google.common.io.CharSource$CharSequenceCharSource$1 */
        /* JADX INFO: loaded from: classes12.dex */
        class C113531 extends AbstractIterator<String> {

            /* JADX INFO: renamed from: d */
            Iterator f87826d;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public String mo79611a() {
                if (this.f87826d.hasNext()) {
                    String str = (String) this.f87826d.next();
                    if (this.f87826d.hasNext() || !str.isEmpty()) {
                        return str;
                    }
                }
                return (String) m79612b();
            }
        }

        protected CharSequenceCharSource(CharSequence charSequence) {
            this.f87825a = (CharSequence) Preconditions.m79303q(charSequence);
        }

        @Override // com.google.common.p200io.CharSource
        /* JADX INFO: renamed from: a */
        public Reader mo81527a() {
            return new CharSequenceReader(this.f87825a);
        }

        public String toString() {
            String strM79172h = Ascii.m79172h(this.f87825a, 30, "...");
            StringBuilder sb = new StringBuilder(String.valueOf(strM79172h).length() + 17);
            sb.append("CharSource.wrap(");
            sb.append(strM79172h);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class ConcatenatedCharSource extends CharSource {

        /* JADX INFO: renamed from: a */
        private final Iterable f87827a;

        @Override // com.google.common.p200io.CharSource
        /* JADX INFO: renamed from: a */
        public Reader mo81527a() {
            return new MultiReader(this.f87827a.iterator());
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87827a);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
            sb.append("CharSource.concat(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class EmptyCharSource extends StringCharSource {

        /* JADX INFO: renamed from: c */
        private static final EmptyCharSource f87828c = new EmptyCharSource();

        private EmptyCharSource() {
            super("");
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource
        public String toString() {
            return "CharSource.empty()";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class StringCharSource extends CharSequenceCharSource {
        protected StringCharSource(String str) {
            super(str);
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource, com.google.common.p200io.CharSource
        /* JADX INFO: renamed from: a */
        public Reader mo81527a() {
            return new StringReader((String) this.f87825a);
        }
    }

    protected CharSource() {
    }

    /* JADX INFO: renamed from: a */
    public abstract Reader mo81527a();
}
