package org.prateek.SOLIDPrinciples.LSP.GoodCode;

public class Main {

    public static void readAnyFile(ReadableFile file){
        file.read();
    }

    public static void main(String[] args) {
        ReadableFile readableFile = new ReadOnlyFile();
        readableFile.read();

        WritableFile writableFile = new WritableFile();
        writableFile.read();
        writableFile.write();

        readAnyFile(readableFile);
        readAnyFile(writableFile);

        //also
        ReadableFile readableFile1 = new ReadableFile();
        ReadableFile readableFile2 = new WritableFile();
        readableFile1.read();
        readableFile2.read();
    }
}
