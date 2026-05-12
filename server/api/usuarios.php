<?php
require __DIR__ . '/db.php';

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'POST') {
  // cria usuário
  $d = body_json();
  foreach (['nome','email','senha'] as $f) { if (empty($d[$f])) { http_response_code(400); echo json_encode(['error'=>"$f obrigatório"]); exit; } }
  $st = $pdo->prepare("INSERT INTO usuarios (nome,email,senha) VALUES (:nome,:email,:senha)");
  $st->execute(['nome'=>$d['nome'],'email'=>$d['email'],'senha'=>$d['senha']]);
  echo json_encode(['id' => intval($pdo->lastInsertId())]);
  exit;
}

if ($method === 'GET') {
  // lista usuários
  $st = $pdo->query("SELECT id,nome,email FROM usuarios ORDER BY id");
  echo json_encode($st->fetchAll());
  exit;
}

http_response_code(405);
echo json_encode(['error' => 'Método não suportado']);
