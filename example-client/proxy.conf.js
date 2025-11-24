const example_SERVER = process.env.example_SERVER || 'http://localhost:8080';

const PROXY_CONFIG = [
  {
    context: ['/api'],
    target: example_SERVER,
    secure: false
  }
];

module.exports = PROXY_CONFIG;
