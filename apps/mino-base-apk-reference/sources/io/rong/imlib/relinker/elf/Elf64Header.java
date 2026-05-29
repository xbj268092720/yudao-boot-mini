package io.rong.imlib.relinker.elf;

import io.rong.imlib.relinker.elf.Elf;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes3.dex */
public class Elf64Header extends Elf.Header {
    private final ElfParser parser;

    public Elf64Header(final boolean bigEndian, final ElfParser parser) throws IOException {
        this.bigEndian = bigEndian;
        this.parser = parser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.type = parser.readHalf(byteBufferAllocate, 16L);
        this.phoff = parser.readLong(byteBufferAllocate, 32L);
        this.shoff = parser.readLong(byteBufferAllocate, 40L);
        this.phentsize = parser.readHalf(byteBufferAllocate, 54L);
        this.phnum = parser.readHalf(byteBufferAllocate, 56L);
        this.shentsize = parser.readHalf(byteBufferAllocate, 58L);
        this.shnum = parser.readHalf(byteBufferAllocate, 60L);
        this.shstrndx = parser.readHalf(byteBufferAllocate, 62L);
    }

    @Override // io.rong.imlib.relinker.elf.Elf.Header
    public Elf.SectionHeader getSectionHeader(final int index) throws IOException {
        return new Section64Header(this.parser, this, index);
    }

    @Override // io.rong.imlib.relinker.elf.Elf.Header
    public Elf.ProgramHeader getProgramHeader(final long index) throws IOException {
        return new Program64Header(this.parser, this, index);
    }

    @Override // io.rong.imlib.relinker.elf.Elf.Header
    public Elf.DynamicStructure getDynamicStructure(final long baseOffset, final int index) throws IOException {
        return new Dynamic64Structure(this.parser, this, baseOffset, index);
    }
}
