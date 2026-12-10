package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.graph.SuccessorsFunction;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Files {

    /* JADX INFO: renamed from: a */
    private static final SuccessorsFunction f87850a = new SuccessorsFunction<File>() { // from class: com.google.common.io.Files.2
        @Override // com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Iterable mo81254a(File file) {
            File[] fileArrListFiles;
            return (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) ? ImmutableList.m80208z() : Collections.unmodifiableList(Arrays.asList(fileArrListFiles));
        }
    };

    /* JADX INFO: renamed from: com.google.common.io.Files$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C113561 implements LineProcessor<List<String>> {
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class FileByteSink extends ByteSink {

        /* JADX INFO: renamed from: a */
        private final File f87851a;

        /* JADX INFO: renamed from: b */
        private final ImmutableSet f87852b;

        public String toString() {
            String strValueOf = String.valueOf(this.f87851a);
            String strValueOf2 = String.valueOf(this.f87852b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20 + strValueOf2.length());
            sb.append("Files.asByteSink(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class FileByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        private final File f87853a;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileInputStream mo81520a() {
            return new FileInputStream(this.f87853a);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87853a);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("Files.asByteSource(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private enum FilePredicate implements Predicate<File> {
        IS_DIRECTORY { // from class: com.google.common.io.Files.FilePredicate.1
            @Override // com.google.common.base.Predicate
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(File file) {
                return file.isDirectory();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isDirectory()";
            }
        },
        IS_FILE { // from class: com.google.common.io.Files.FilePredicate.2
            @Override // com.google.common.base.Predicate
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(File file) {
                return file.isFile();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isFile()";
            }
        };

        /* synthetic */ FilePredicate(C113561 c113561) {
            this();
        }
    }
}
