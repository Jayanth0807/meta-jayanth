DESCRIPTION = "Multiple C-files recipes"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://main.c \
	   file://fun.c"

S= "${WORKDIR}"

do_compile() {
	
	bbnote "Compilation Started"
	bberror "Fatal Error"
	bbdebug 1 "Debbugging Initiated"
	${CC} main.c fun.c ${LDFLAGS} -o  main
	bbnote "Compilation Ended"
}

do_install() {

	bbwarn "Installation Started"
	install -d ${D}${bindir}
	install -m 0755 main ${D}${bindir}
	bbwarn "Installation completed"
}

