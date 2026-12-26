@Library('wf-ci') _

wfBuild(
    repo: 'Boxy',
    upstream: ['voxy/multiversion'],
    await: ['voxy/multiversion'],
    jdk: '21',
    branches: ['1.21.1'],
    prepare: '''
mkdir -p libs
curl --fail --location --proto '=https' --proto-redir '=https' --output 'libs/voxy-0.2.17-beta+1.21.1-neoforge.jar' \\
  'https://github.com/Warfactory-Official/voxy/releases/download/latest/1.21.1-neoforge-voxy-0.2.17-beta%2B1.21.1-neoforge.jar'
''',
    build: 'build --no-daemon --console=plain',
    publish: 'publish --no-daemon --stacktrace',
    latest: [
        tag: 'latest',
        title: 'Latest Boxy build (${sha})',
        notes: 'Automated Boxy NeoForge 1.21.1 build of ${sha}. Install the single Boxy jar; Voxy is downloaded separately at client startup.',
        filesCmd: 'ls build/libs/boxy-*.jar',
        latest: false,
    ],
)
