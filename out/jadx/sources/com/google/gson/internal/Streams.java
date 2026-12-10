package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class Streams {

    /* JADX INFO: loaded from: classes3.dex */
    private static final class AppendableWriter extends Writer {

        /* JADX INFO: renamed from: b */
        private final Appendable f92762b;

        /* JADX INFO: renamed from: c */
        private final CurrentWrite f92763c = new CurrentWrite();

        /* JADX INFO: loaded from: classes10.dex */
        private static class CurrentWrite implements CharSequence {

            /* JADX INFO: renamed from: b */
            private char[] f92764b;

            /* JADX INFO: renamed from: c */
            private String f92765c;

            private CurrentWrite() {
            }

            /* JADX INFO: renamed from: a */
            void m87235a(char[] cArr) {
                this.f92764b = cArr;
                this.f92765c = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i3) {
                return this.f92764b[i3];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f92764b.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i3, int i4) {
                return new String(this.f92764b, i3, i4 - i3);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f92765c == null) {
                    this.f92765c = new String(this.f92764b);
                }
                return this.f92765c;
            }
        }

        AppendableWriter(Appendable appendable) {
            this.f92762b = appendable;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f92762b.append(charSequence);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i3, int i4) throws IOException {
            this.f92762b.append(charSequence, i3, i4);
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i3) throws IOException {
            this.f92762b.append((char) i3);
        }

        @Override // java.io.Writer
        public void write(String str, int i3, int i4) throws IOException {
            Objects.requireNonNull(str);
            this.f92762b.append(str, i3, i4 + i3);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i4) throws IOException {
            this.f92763c.m87235a(cArr);
            this.f92762b.append(this.f92763c, i3, i4 + i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static JsonElement m87232a(JsonReader jsonReader) {
        boolean z2;
        try {
            try {
                jsonReader.mo87267Y();
                z2 = false;
                try {
                    return (JsonElement) TypeAdapters.f92877V.mo87095b(jsonReader);
                } catch (EOFException e3) {
                    e = e3;
                    if (z2) {
                        return JsonNull.f92665b;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (EOFException e4) {
                e = e4;
                z2 = true;
            }
        } catch (MalformedJsonException e5) {
            throw new JsonSyntaxException(e5);
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        } catch (NumberFormatException e7) {
            throw new JsonSyntaxException(e7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m87233b(JsonElement jsonElement, JsonWriter jsonWriter) {
        TypeAdapters.f92877V.mo87096d(jsonWriter, jsonElement);
    }

    /* JADX INFO: renamed from: c */
    public static Writer m87234c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new AppendableWriter(appendable);
    }
}
