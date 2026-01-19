inherit core-image

IMAGE_INSTALL += "usbutils"

#dropbear SSH server
IMAGE_FEATURES = "ssh-server-dropbear debug-tweaks tools-debug"
IMAGE_FEATURES += "splash"

IMAGE_LINGUAS = "zh-cn"
IMAGE_NAME = "myjay"
IMAGE_INSTALL += "myhello"
IMAGE_INSTALL += "main"
IMAGE_INSTALL += "mymakefile"
IMAGE_INSTALL += "mystatic-staticdev"
IMAGE_INSTALL += "mydynamic"
IMAGE_INSTALL += "mycmake"
#IMAGE_INSTALL += "mygit"
